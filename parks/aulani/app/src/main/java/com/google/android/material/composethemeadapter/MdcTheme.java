package com.google.android.material.composethemeadapter;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.Colors;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.material.Shapes;
import androidx.compose.material.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.content.res.TypedArrayKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MdcTheme.kt */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\\\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\r0\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001aR\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00060\bR\u00020\t8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"emptyShapes", "Landroidx/compose/material/Shapes;", "sThemeGetKeyMethod", "Ljava/lang/reflect/Method;", "sThemeGetKeyMethodFetched", "", "key", "", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "getKey", "(Landroid/content/res/Resources$Theme;)Ljava/lang/Object;", "MdcTheme", "", "context", "Landroid/content/Context;", "readColors", "readTypography", "readShapes", "setTextColors", "setDefaultFontFamily", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroid/content/Context;ZZZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "createMdcTheme", "Lcom/google/android/material/composethemeadapter/ThemeParameters;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "materialLib_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MdcTheme {
    private static final Shapes emptyShapes = new Shapes((CornerBasedShape) null, (CornerBasedShape) null, (CornerBasedShape) null, 7, (DefaultConstructorMarker) null);
    private static Method sThemeGetKeyMethod;
    private static boolean sThemeGetKeyMethodFetched;

    /* JADX WARN: Code duplicated, block: B:100:0x0142  */
    /* JADX WARN: Code duplicated, block: B:103:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x015a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0198  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:130:0x0206  */
    /* JADX WARN: Code duplicated, block: B:133:0x0216  */
    /* JADX WARN: Code duplicated, block: B:136:0x0239  */
    /* JADX WARN: Code duplicated, block: B:141:0x024f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112 A[PHI: r2 r19 r22 r23 r24 r25
  0x0112: PHI (r2v18 int) = (r2v13 int), (r2v19 int) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r19v2 android.content.Context) = (r19v0 android.content.Context), (r19v3 android.content.Context) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r22v2 boolean) = (r22v0 boolean), (r22v3 boolean) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r23v2 boolean) = (r23v0 boolean), (r23v3 boolean) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r24v2 boolean) = (r24v0 boolean), (r24v3 boolean) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x0112: PHI (r25v2 boolean) = (r25v0 boolean), (r25v3 boolean) binds: [B:102:0x014d, B:88:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x0139  */
    /* JADX WARN: Code duplicated, block: B:96:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x013f  */
    public static final void MdcTheme(Context context, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        boolean z6;
        int i3;
        boolean z7;
        int i4;
        int i5;
        boolean z8;
        int i6;
        int i7;
        boolean z9;
        int i8;
        int i9;
        boolean z10;
        int i10;
        int i11;
        int i12;
        Context context2;
        Context context3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Resources.Theme theme;
        Method method;
        Object theme2;
        LayoutDirection layoutDirection;
        boolean zChanged;
        Object objRememberedValue;
        Colors colors;
        Typography typography;
        Shapes shapes;
        final Context context4;
        final boolean z16;
        final boolean z17;
        final boolean z18;
        final boolean z19;
        final boolean z20;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(function2, FirebaseAnalytics.Param.CONTENT);
        Composer composerStartRestartGroup = composer.startRestartGroup(1123331981);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MdcTheme)P(1,2,4,3,6,5)");
        int i13 = i2 & 1;
        final int i14 = i13 != 0 ? i | 2 : i;
        int i15 = i2 & 2;
        if (i15 == 0) {
            if ((i & 112) == 0) {
                z6 = z;
                i14 |= composerStartRestartGroup.changed(z6) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 != 0) {
                if ((i & 896) == 0) {
                    z7 = z2;
                    if (composerStartRestartGroup.changed(z7)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                    i14 |= i4;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    if ((i & 7168) == 0) {
                        z8 = z3;
                        if (composerStartRestartGroup.changed(z8)) {
                            i6 = 2048;
                        } else {
                            i6 = 1024;
                        }
                        i14 |= i6;
                    }
                    i7 = i2 & 16;
                    if (i7 != 0) {
                        if ((57344 & i) == 0) {
                            z9 = z4;
                            if (composerStartRestartGroup.changed(z9)) {
                                i8 = 16384;
                            } else {
                                i8 = 8192;
                            }
                            i14 |= i8;
                        }
                        i9 = i2 & 32;
                        if (i9 != 0) {
                            if ((458752 & i) == 0) {
                                z10 = z5;
                                if (composerStartRestartGroup.changed(z10)) {
                                    i10 = 131072;
                                } else {
                                    i10 = 65536;
                                }
                                i14 |= i10;
                            }
                            if ((i2 & 64) != 0) {
                                if ((i & 3670016) == 0) {
                                    if (composerStartRestartGroup.changed(function2)) {
                                        i11 = 1048576;
                                    } else {
                                        i11 = 524288;
                                    }
                                }
                                if (i13 == 1) {
                                    i12 = i13;
                                    if ((i14 & 2995931) != 599186 && composerStartRestartGroup.getSkipping()) {
                                        composerStartRestartGroup.skipToGroupEnd();
                                        context4 = context;
                                        z16 = z6;
                                        z17 = z7;
                                        z18 = z8;
                                        z19 = z9;
                                        z20 = z10;
                                    }
                                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        return;
                                    }
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer2, int i16) {
                                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                        }
                                    });
                                }
                                i12 = i13;
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i12 != 0) {
                                        CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                        Object objConsume = composerStartRestartGroup.consume(localContext);
                                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                        context2 = (Context) objConsume;
                                        i14 &= -15;
                                    } else {
                                        context2 = context;
                                    }
                                    if (i15 != 0) {
                                        z6 = true;
                                    }
                                    if (i3 != 0) {
                                        z7 = true;
                                    }
                                    if (i5 != 0) {
                                        z8 = true;
                                    }
                                    if (i7 != 0) {
                                        z9 = false;
                                    }
                                    context3 = context2;
                                    z11 = z6;
                                    z12 = z7;
                                    z13 = z8;
                                    z14 = z9;
                                    if (i9 != 0) {
                                        z15 = false;
                                    }
                                    composerStartRestartGroup.endDefaults();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                                    }
                                    theme = context3.getTheme();
                                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                                    if (!sThemeGetKeyMethodFetched) {
                                        try {
                                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                            declaredMethod.setAccessible(true);
                                            sThemeGetKeyMethod = declaredMethod;
                                        } catch (ReflectiveOperationException unused) {
                                        }
                                        sThemeGetKeyMethodFetched = true;
                                    }
                                    method = sThemeGetKeyMethod;
                                    theme2 = null;
                                    if (method != null && method != null) {
                                        try {
                                            theme2 = method.invoke(theme, new Object[0]);
                                        } catch (ReflectiveOperationException unused2) {
                                            theme2 = Unit.INSTANCE;
                                        }
                                    }
                                    if (theme2 == null) {
                                        theme2 = context3.getTheme();
                                    }
                                    CompositionLocal localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    layoutDirection = (LayoutDirection) objConsume2;
                                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                    zChanged = composerStartRestartGroup.changed(theme2);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    composerStartRestartGroup.endReplaceableGroup();
                                    ThemeParameters themeParameters = (ThemeParameters) objRememberedValue;
                                    colors = themeParameters.getColors();
                                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                                    if (colors == null) {
                                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                                    }
                                    Colors colors2 = colors;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    typography = themeParameters.getTypography();
                                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                                    if (typography == null) {
                                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                                    }
                                    Typography typography2 = typography;
                                    composerStartRestartGroup.endReplaceableGroup();
                                    shapes = themeParameters.getShapes();
                                    if (shapes == null) {
                                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                                    }
                                    MaterialThemeKt.MaterialTheme(colors2, typography2, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer2, int i16) {
                                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                                }
                                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer2.skipToGroupEnd();
                                        }
                                    }), composerStartRestartGroup, 3072, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    context4 = context3;
                                    z16 = z11;
                                    z17 = z12;
                                    z18 = z13;
                                    z19 = z14;
                                    z20 = z15;
                                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                    if (scopeUpdateScopeEndRestartGroup == null) {
                                        return;
                                    }
                                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer2, int i16) {
                                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                        }
                                    });
                                }
                                composerStartRestartGroup.skipToGroupEnd();
                                if (i12 != 0) {
                                    i14 &= -15;
                                }
                                context3 = context;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                z15 = z10;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                                }
                                theme = context3.getTheme();
                                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                                if (!sThemeGetKeyMethodFetched) {
                                    Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                    declaredMethod2.setAccessible(true);
                                    sThemeGetKeyMethod = declaredMethod2;
                                    sThemeGetKeyMethodFetched = true;
                                }
                                method = sThemeGetKeyMethod;
                                theme2 = null;
                                if (method != null) {
                                    theme2 = method.invoke(theme, new Object[0]);
                                }
                                if (theme2 == null) {
                                    theme2 = context3.getTheme();
                                }
                                CompositionLocal localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume3 = composerStartRestartGroup.consume(localLayoutDirection2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                layoutDirection = (LayoutDirection) objConsume3;
                                composerStartRestartGroup.startReplaceableGroup(1157296644);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(theme2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged) {
                                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                ThemeParameters themeParameters2 = (ThemeParameters) objRememberedValue;
                                colors = themeParameters2.getColors();
                                composerStartRestartGroup.startReplaceableGroup(-755929778);
                                if (colors == null) {
                                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                                }
                                Colors colors3 = colors;
                                composerStartRestartGroup.endReplaceableGroup();
                                typography = themeParameters2.getTypography();
                                composerStartRestartGroup.startReplaceableGroup(-755929713);
                                if (typography == null) {
                                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                                }
                                Typography typography3 = typography;
                                composerStartRestartGroup.endReplaceableGroup();
                                shapes = themeParameters2.getShapes();
                                if (shapes == null) {
                                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                                }
                                MaterialThemeKt.MaterialTheme(colors3, typography3, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                            }
                                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer2.skipToGroupEnd();
                                    }
                                }), composerStartRestartGroup, 3072, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                context4 = context3;
                                z16 = z11;
                                z17 = z12;
                                z18 = z13;
                                z19 = z14;
                                z20 = z15;
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i11 = 1572864;
                            i14 |= i11;
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume4 = composerStartRestartGroup.consume(localContext2);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume4;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume5 = composerStartRestartGroup.consume(localContext3);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume5;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod3.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod3;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume6 = composerStartRestartGroup.consume(localLayoutDirection3);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume6;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters3 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters3.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors4 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters3.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography4 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters3.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors4, typography4, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i14 |= 196608;
                        z10 = z5;
                        if ((i2 & 64) != 0) {
                            if ((i & 3670016) == 0) {
                                if (composerStartRestartGroup.changed(function2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume7 = composerStartRestartGroup.consume(localContext4);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume7;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume8 = composerStartRestartGroup.consume(localContext5);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume8;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod4 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod4.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod4;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection4 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume9 = composerStartRestartGroup.consume(localLayoutDirection4);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume9;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters4 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters4.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors5 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters4.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography5 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters4.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors5, typography5, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i11 = 1572864;
                        i14 |= i11;
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume10 = composerStartRestartGroup.consume(localContext6);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume10;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11 = composerStartRestartGroup.consume(localContext7);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod5 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod5.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod5;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection5 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume12 = composerStartRestartGroup.consume(localLayoutDirection5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume12;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters5 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters5.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors6 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters5.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography6 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters5.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors6, typography6, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i14 |= 24576;
                    z9 = z4;
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        if ((458752 & i) == 0) {
                            z10 = z5;
                            if (composerStartRestartGroup.changed(z10)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i14 |= i10;
                        }
                        if ((i2 & 64) != 0) {
                            if ((i & 3670016) == 0) {
                                if (composerStartRestartGroup.changed(function2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume13 = composerStartRestartGroup.consume(localContext8);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume13;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext9 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume14 = composerStartRestartGroup.consume(localContext9);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume14;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod6 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod6.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod6;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection6 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume15 = composerStartRestartGroup.consume(localLayoutDirection6);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume15;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters6 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters6.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors7 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters6.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography7 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters6.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors7, typography7, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i11 = 1572864;
                        i14 |= i11;
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext10 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume16 = composerStartRestartGroup.consume(localContext10);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume16;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext11 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume17 = composerStartRestartGroup.consume(localContext11);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume17;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod7 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod7.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod7;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection7 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume18 = composerStartRestartGroup.consume(localLayoutDirection7);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume18;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters7 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters7.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors8 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters7.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography8 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters7.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors8, typography8, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i14 |= 196608;
                    z10 = z5;
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext12 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume19 = composerStartRestartGroup.consume(localContext12);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume19;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext13 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume110 = composerStartRestartGroup.consume(localContext13);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume110;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod8 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod8.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod8;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection8 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111 = composerStartRestartGroup.consume(localLayoutDirection8);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume111;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters8 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters8.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors9 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters8.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography9 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters8.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors9, typography9, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext14 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume112 = composerStartRestartGroup.consume(localContext14);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume112;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext15 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume113 = composerStartRestartGroup.consume(localContext15);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume113;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod9 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod9.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod9;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection9 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume114 = composerStartRestartGroup.consume(localLayoutDirection9);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume114;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters9 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters9.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors10 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters9.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography10 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters9.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors10, typography10, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 3072;
                z8 = z3;
                i7 = i2 & 16;
                if (i7 != 0) {
                    if ((57344 & i) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i14 |= i8;
                    }
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        if ((458752 & i) == 0) {
                            z10 = z5;
                            if (composerStartRestartGroup.changed(z10)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i14 |= i10;
                        }
                        if ((i2 & 64) != 0) {
                            if ((i & 3670016) == 0) {
                                if (composerStartRestartGroup.changed(function2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext16 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume115 = composerStartRestartGroup.consume(localContext16);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume115;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext17 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume116 = composerStartRestartGroup.consume(localContext17);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume116;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod10 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod10.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod10;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection10 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume117 = composerStartRestartGroup.consume(localLayoutDirection10);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume117;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters10 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters10.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors11 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters10.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography11 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters10.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors11, typography11, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i11 = 1572864;
                        i14 |= i11;
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext18 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume118 = composerStartRestartGroup.consume(localContext18);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume118;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext19 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume119 = composerStartRestartGroup.consume(localContext19);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume119;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod11 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod11.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod11;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection11 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1110 = composerStartRestartGroup.consume(localLayoutDirection11);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume1110;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters11 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters11.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors12 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters11.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography12 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters11.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors12, typography12, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i14 |= 196608;
                    z10 = z5;
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext110 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1111 = composerStartRestartGroup.consume(localContext110);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1111;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext111 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1112 = composerStartRestartGroup.consume(localContext111);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1112;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod12 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod12.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod12;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection12 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1113 = composerStartRestartGroup.consume(localLayoutDirection12);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume1113;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters12 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters12.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors13 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters12.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography13 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters12.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors13, typography13, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext112 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1114 = composerStartRestartGroup.consume(localContext112);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1114;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext113 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1115 = composerStartRestartGroup.consume(localContext113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1115;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod13 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod13.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod13;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection13 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1116 = composerStartRestartGroup.consume(localLayoutDirection13);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1116;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters13 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters13.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors14 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters13.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography14 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters13.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors14, typography14, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 24576;
                z9 = z4;
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext114 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1117 = composerStartRestartGroup.consume(localContext114);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1117;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext115 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1118 = composerStartRestartGroup.consume(localContext115);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1118;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod14 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod14.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod14;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection14 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1119 = composerStartRestartGroup.consume(localLayoutDirection14);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume1119;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters14 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters14.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors15 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters14.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography15 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters14.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors15, typography15, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext116 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11110 = composerStartRestartGroup.consume(localContext116);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11110;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext117 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111 = composerStartRestartGroup.consume(localContext117);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod15 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod15.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod15;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection15 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11112 = composerStartRestartGroup.consume(localLayoutDirection15);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume11112;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters15 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters15.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors16 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters15.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography16 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters15.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors16, typography16, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext118 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11113 = composerStartRestartGroup.consume(localContext118);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11113;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext119 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11114 = composerStartRestartGroup.consume(localContext119);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11114;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod16 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod16.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod16;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection16 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11115 = composerStartRestartGroup.consume(localLayoutDirection16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume11115;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters16 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters16.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors17 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters16.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography17 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters16.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors17, typography17, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext1110 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11116 = composerStartRestartGroup.consume(localContext1110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11116;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext1111 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11117 = composerStartRestartGroup.consume(localContext1111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11117;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod17 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod17.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod17;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection17 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11118 = composerStartRestartGroup.consume(localLayoutDirection17);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11118;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters17 = (ThemeParameters) objRememberedValue;
                colors = themeParameters17.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors18 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters17.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography18 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters17.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors18, typography18, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 384;
            z7 = z2;
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    z8 = z3;
                    if (composerStartRestartGroup.changed(z8)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i14 |= i6;
                }
                i7 = i2 & 16;
                if (i7 != 0) {
                    if ((57344 & i) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i14 |= i8;
                    }
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        if ((458752 & i) == 0) {
                            z10 = z5;
                            if (composerStartRestartGroup.changed(z10)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i14 |= i10;
                        }
                        if ((i2 & 64) != 0) {
                            if ((i & 3670016) == 0) {
                                if (composerStartRestartGroup.changed(function2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext1112 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume11119 = composerStartRestartGroup.consume(localContext1112);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume11119;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext1113 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume111110 = composerStartRestartGroup.consume(localContext1113);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume111110;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod18 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod18.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod18;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection18 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111 = composerStartRestartGroup.consume(localLayoutDirection18);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume111111;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters18 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters18.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors19 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters18.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography19 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters18.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors19, typography19, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i11 = 1572864;
                        i14 |= i11;
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext1114 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111112 = composerStartRestartGroup.consume(localContext1114);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111112;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext1115 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111113 = composerStartRestartGroup.consume(localContext1115);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111113;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod19 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod19.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod19;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection19 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111114 = composerStartRestartGroup.consume(localLayoutDirection19);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume111114;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters19 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters19.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors110 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters19.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography110 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters19.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors110, typography110, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i14 |= 196608;
                    z10 = z5;
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext1116 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111115 = composerStartRestartGroup.consume(localContext1116);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111115;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext1117 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111116 = composerStartRestartGroup.consume(localContext1117);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111116;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod110 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod110.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod110;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection110 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111117 = composerStartRestartGroup.consume(localLayoutDirection110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume111117;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters110 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters110.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors111 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters110.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography111 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters110.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors111, typography111, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext1118 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111118 = composerStartRestartGroup.consume(localContext1118);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111118;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext1119 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111119 = composerStartRestartGroup.consume(localContext1119);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111119;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod111 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod111.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod111;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection111 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111110 = composerStartRestartGroup.consume(localLayoutDirection111);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111110;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters111 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters111.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors112 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters111.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography112 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters111.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors112, typography112, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 24576;
                z9 = z4;
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext11110 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1111111 = composerStartRestartGroup.consume(localContext11110);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1111111;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext11111 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1111112 = composerStartRestartGroup.consume(localContext11111);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1111112;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod112 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod112.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod112;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection112 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111113 = composerStartRestartGroup.consume(localLayoutDirection112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume1111113;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters112 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters112.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors113 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters112.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography113 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters112.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors113, typography113, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11112 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111114 = composerStartRestartGroup.consume(localContext11112);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111114;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11113 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111115 = composerStartRestartGroup.consume(localContext11113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111115;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod113 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod113.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod113;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection113 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111116 = composerStartRestartGroup.consume(localLayoutDirection113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111116;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters113 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters113.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors114 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters113.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography114 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters113.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors114, typography114, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11114 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111117 = composerStartRestartGroup.consume(localContext11114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111117;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11115 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111118 = composerStartRestartGroup.consume(localContext11115);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111118;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod114 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod114.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod114;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection114 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111119 = composerStartRestartGroup.consume(localLayoutDirection114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111119;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters114 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters114.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors115 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters114.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography115 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters114.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors115, typography115, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext11116 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111110 = composerStartRestartGroup.consume(localContext11116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111110;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext11117 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111 = composerStartRestartGroup.consume(localContext11117);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod115 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod115.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod115;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection115 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111112 = composerStartRestartGroup.consume(localLayoutDirection115);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11111112;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters115 = (ThemeParameters) objRememberedValue;
                colors = themeParameters115.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors116 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters115.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography116 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters115.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors116, typography116, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 3072;
            z8 = z3;
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((57344 & i) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i14 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext11118 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111113 = composerStartRestartGroup.consume(localContext11118);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111113;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext11119 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111114 = composerStartRestartGroup.consume(localContext11119);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111114;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod116 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod116.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod116;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection116 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111115 = composerStartRestartGroup.consume(localLayoutDirection116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume11111115;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters116 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters116.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors117 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters116.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography117 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters116.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors117, typography117, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111116 = composerStartRestartGroup.consume(localContext111110);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111116;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111117 = composerStartRestartGroup.consume(localContext111111);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111117;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod117 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod117.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod117;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection117 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11111118 = composerStartRestartGroup.consume(localLayoutDirection117);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume11111118;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters117 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters117.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors118 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters117.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography118 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters117.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors118, typography118, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111119 = composerStartRestartGroup.consume(localContext111112);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111119;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111110 = composerStartRestartGroup.consume(localContext111113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111110;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod118 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod118.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod118;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection118 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111 = composerStartRestartGroup.consume(localLayoutDirection118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume111111111;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters118 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters118.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors119 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters118.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography119 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters118.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors119, typography119, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111112 = composerStartRestartGroup.consume(localContext111114);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111112;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111113 = composerStartRestartGroup.consume(localContext111115);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111113;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod119 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod119.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod119;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection119 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume111111114 = composerStartRestartGroup.consume(localLayoutDirection119);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume111111114;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters119 = (ThemeParameters) objRememberedValue;
                colors = themeParameters119.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1110 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters119.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1110 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters119.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1110, typography1110, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 24576;
            z9 = z4;
            i9 = i2 & 32;
            if (i9 != 0) {
                if ((458752 & i) == 0) {
                    z10 = z5;
                    if (composerStartRestartGroup.changed(z10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i14 |= i10;
                }
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111115 = composerStartRestartGroup.consume(localContext111116);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111115;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111116 = composerStartRestartGroup.consume(localContext111117);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111116;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod1110 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod1110.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod1110;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection1110 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111117 = composerStartRestartGroup.consume(localLayoutDirection1110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume111111117;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters1110 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters1110.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors1111 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters1110.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography1111 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters1110.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors1111, typography1111, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111118 = composerStartRestartGroup.consume(localContext111118);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111118;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111119 = composerStartRestartGroup.consume(localContext111119);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111119;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod1111 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod1111.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod1111;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection1111 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume1111111110 = composerStartRestartGroup.consume(localLayoutDirection1111);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume1111111110;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters1111 = (ThemeParameters) objRememberedValue;
                colors = themeParameters1111.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1112 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters1111.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1112 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters1111.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1112, typography1112, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 196608;
            z10 = z5;
            if ((i2 & 64) != 0) {
                if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext1111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111 = composerStartRestartGroup.consume(localContext1111110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111111;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111112 = composerStartRestartGroup.consume(localContext1111111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111112;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod1112 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod1112.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod1112;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection1112 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume1111111113 = composerStartRestartGroup.consume(localLayoutDirection1112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume1111111113;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters1112 = (ThemeParameters) objRememberedValue;
                colors = themeParameters1112.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1113 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters1112.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1113 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters1112.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1113, typography1113, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i11 = 1572864;
            i14 |= i11;
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext1111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111114 = composerStartRestartGroup.consume(localContext1111112);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111114;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext1111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111115 = composerStartRestartGroup.consume(localContext1111113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111115;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod1113 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod1113.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod1113;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection1113 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume1111111116 = composerStartRestartGroup.consume(localLayoutDirection1113);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume1111111116;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters1113 = (ThemeParameters) objRememberedValue;
            colors = themeParameters1113.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors1114 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters1113.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography1114 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters1113.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors1114, typography1114, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i14 |= 48;
        z6 = z;
        i3 = i2 & 4;
        if (i3 != 0) {
            if ((i & 896) == 0) {
                z7 = z2;
                if (composerStartRestartGroup.changed(z7)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i14 |= i4;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    z8 = z3;
                    if (composerStartRestartGroup.changed(z8)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i14 |= i6;
                }
                i7 = i2 & 16;
                if (i7 != 0) {
                    if ((57344 & i) == 0) {
                        z9 = z4;
                        if (composerStartRestartGroup.changed(z9)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i14 |= i8;
                    }
                    i9 = i2 & 32;
                    if (i9 != 0) {
                        if ((458752 & i) == 0) {
                            z10 = z5;
                            if (composerStartRestartGroup.changed(z10)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i14 |= i10;
                        }
                        if ((i2 & 64) != 0) {
                            if ((i & 3670016) == 0) {
                                if (composerStartRestartGroup.changed(function2)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (i13 == 1) {
                                i12 = i13;
                                if ((i14 & 2995931) != 599186) {
                                }
                                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                                if (scopeUpdateScopeEndRestartGroup == null) {
                                    return;
                                }
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer2, int i16) {
                                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                    }
                                });
                            }
                            i12 = i13;
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i12 != 0) {
                                    CompositionLocal localContext1111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume1111111117 = composerStartRestartGroup.consume(localContext1111114);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume1111111117;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            } else {
                                if (i12 != 0) {
                                    CompositionLocal localContext1111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                    Object objConsume1111111118 = composerStartRestartGroup.consume(localContext1111115);
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    context2 = (Context) objConsume1111111118;
                                    i14 &= -15;
                                } else {
                                    context2 = context;
                                }
                                if (i15 != 0) {
                                    z6 = true;
                                }
                                if (i3 != 0) {
                                    z7 = true;
                                }
                                if (i5 != 0) {
                                    z8 = true;
                                }
                                if (i7 != 0) {
                                    z9 = false;
                                }
                                context3 = context2;
                                z11 = z6;
                                z12 = z7;
                                z13 = z8;
                                z14 = z9;
                                if (i9 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z10;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                            }
                            theme = context3.getTheme();
                            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                            if (!sThemeGetKeyMethodFetched) {
                                Method declaredMethod1114 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                                declaredMethod1114.setAccessible(true);
                                sThemeGetKeyMethod = declaredMethod1114;
                                sThemeGetKeyMethodFetched = true;
                            }
                            method = sThemeGetKeyMethod;
                            theme2 = null;
                            if (method != null) {
                                theme2 = method.invoke(theme, new Object[0]);
                            }
                            if (theme2 == null) {
                                theme2 = context3.getTheme();
                            }
                            CompositionLocal localLayoutDirection1114 = CompositionLocalsKt.getLocalLayoutDirection();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111119 = composerStartRestartGroup.consume(localLayoutDirection1114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (LayoutDirection) objConsume1111111119;
                            composerStartRestartGroup.startReplaceableGroup(1157296644);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(theme2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            ThemeParameters themeParameters1114 = (ThemeParameters) objRememberedValue;
                            colors = themeParameters1114.getColors();
                            composerStartRestartGroup.startReplaceableGroup(-755929778);
                            if (colors == null) {
                                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                            }
                            Colors colors1115 = colors;
                            composerStartRestartGroup.endReplaceableGroup();
                            typography = themeParameters1114.getTypography();
                            composerStartRestartGroup.startReplaceableGroup(-755929713);
                            if (typography == null) {
                                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                            }
                            Typography typography1115 = typography;
                            composerStartRestartGroup.endReplaceableGroup();
                            shapes = themeParameters1114.getShapes();
                            if (shapes == null) {
                                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                            }
                            MaterialThemeKt.MaterialTheme(colors1115, typography1115, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                        }
                                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, 3072, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            context4 = context3;
                            z16 = z11;
                            z17 = z12;
                            z18 = z13;
                            z19 = z14;
                            z20 = z15;
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i11 = 1572864;
                        i14 |= i11;
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext1111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111111110 = composerStartRestartGroup.consume(localContext1111116);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111111110;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext1111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111111111 = composerStartRestartGroup.consume(localContext1111117);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111111111;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod1115 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod1115.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod1115;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection1115 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111112 = composerStartRestartGroup.consume(localLayoutDirection1115);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume11111111112;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters1115 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters1115.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors1116 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters1115.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography1116 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters1115.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors1116, typography1116, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i14 |= 196608;
                    z10 = z5;
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext1111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111111113 = composerStartRestartGroup.consume(localContext1111118);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111111113;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext1111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111111114 = composerStartRestartGroup.consume(localContext1111119);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111111114;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod1116 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod1116.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod1116;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection1116 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111115 = composerStartRestartGroup.consume(localLayoutDirection1116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume11111111115;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters1116 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters1116.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors1117 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters1116.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography1117 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters1116.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors1117, typography1117, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111111116 = composerStartRestartGroup.consume(localContext11111110);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111111116;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111111117 = composerStartRestartGroup.consume(localContext11111111);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111111117;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod1117 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod1117.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod1117;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection1117 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11111111118 = composerStartRestartGroup.consume(localLayoutDirection1117);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume11111111118;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters1117 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters1117.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors1118 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters1117.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography1118 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters1117.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors1118, typography1118, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 24576;
                z9 = z4;
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext11111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume11111111119 = composerStartRestartGroup.consume(localContext11111112);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume11111111119;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext11111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111111111110 = composerStartRestartGroup.consume(localContext11111113);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111111111110;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod1118 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod1118.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod1118;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection1118 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111 = composerStartRestartGroup.consume(localLayoutDirection1118);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume111111111111;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters1118 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters1118.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors1119 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters1118.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography1119 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters1118.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors1119, typography1119, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111112 = composerStartRestartGroup.consume(localContext11111114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111112;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111113 = composerStartRestartGroup.consume(localContext11111115);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111113;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod1119 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod1119.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod1119;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection1119 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111114 = composerStartRestartGroup.consume(localLayoutDirection1119);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume111111111114;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters1119 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters1119.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors11110 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters1119.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography11110 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters1119.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors11110, typography11110, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111115 = composerStartRestartGroup.consume(localContext11111116);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111115;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111116 = composerStartRestartGroup.consume(localContext11111117);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111116;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod11110 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod11110.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod11110;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection11110 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111117 = composerStartRestartGroup.consume(localLayoutDirection11110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume111111111117;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters11110 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters11110.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors11111 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters11110.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography11111 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters11110.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors11111, typography11111, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext11111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111118 = composerStartRestartGroup.consume(localContext11111118);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111118;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext11111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111119 = composerStartRestartGroup.consume(localContext11111119);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111119;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod11111 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod11111.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod11111;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection11111 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume1111111111110 = composerStartRestartGroup.consume(localLayoutDirection11111);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume1111111111110;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters11111 = (ThemeParameters) objRememberedValue;
                colors = themeParameters11111.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors11112 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters11111.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography11112 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters11111.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors11112, typography11112, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 3072;
            z8 = z3;
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((57344 & i) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i14 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext111111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1111111111111 = composerStartRestartGroup.consume(localContext111111110);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1111111111111;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext111111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume1111111111112 = composerStartRestartGroup.consume(localContext111111111);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume1111111111112;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod11112 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod11112.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod11112;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection11112 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111113 = composerStartRestartGroup.consume(localLayoutDirection11112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume1111111111113;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters11112 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters11112.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors11113 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters11112.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography11113 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters11112.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors11113, typography11113, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111114 = composerStartRestartGroup.consume(localContext111111112);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111114;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111115 = composerStartRestartGroup.consume(localContext111111113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111115;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod11113 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod11113.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod11113;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection11113 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111116 = composerStartRestartGroup.consume(localLayoutDirection11113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111111111116;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters11113 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters11113.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors11114 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters11113.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography11114 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters11113.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors11114, typography11114, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111117 = composerStartRestartGroup.consume(localContext111111114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111117;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111118 = composerStartRestartGroup.consume(localContext111111115);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111118;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod11114 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod11114.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod11114;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection11114 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111119 = composerStartRestartGroup.consume(localLayoutDirection11114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111111111119;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters11114 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters11114.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors11115 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters11114.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography11115 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters11114.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors11115, typography11115, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext111111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111110 = composerStartRestartGroup.consume(localContext111111116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111110;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext111111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111111 = composerStartRestartGroup.consume(localContext111111117);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111111;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod11115 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod11115.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod11115;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection11115 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111112 = composerStartRestartGroup.consume(localLayoutDirection11115);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11111111111112;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters11115 = (ThemeParameters) objRememberedValue;
                colors = themeParameters11115.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors11116 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters11115.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography11116 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters11115.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors11116, typography11116, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 24576;
            z9 = z4;
            i9 = i2 & 32;
            if (i9 != 0) {
                if ((458752 & i) == 0) {
                    z10 = z5;
                    if (composerStartRestartGroup.changed(z10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i14 |= i10;
                }
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111111111113 = composerStartRestartGroup.consume(localContext111111118);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111111111113;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111111111114 = composerStartRestartGroup.consume(localContext111111119);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111111111114;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod11116 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod11116.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod11116;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection11116 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11111111111115 = composerStartRestartGroup.consume(localLayoutDirection11116);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume11111111111115;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters11116 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters11116.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors11117 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters11116.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography11117 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters11116.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors11117, typography11117, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111116 = composerStartRestartGroup.consume(localContext1111111110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111116;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111117 = composerStartRestartGroup.consume(localContext1111111111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111117;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod11117 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod11117.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod11117;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection11117 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111118 = composerStartRestartGroup.consume(localLayoutDirection11117);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11111111111118;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters11117 = (ThemeParameters) objRememberedValue;
                colors = themeParameters11117.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors11118 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters11117.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography11118 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters11117.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors11118, typography11118, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 196608;
            z10 = z5;
            if ((i2 & 64) != 0) {
                if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111119 = composerStartRestartGroup.consume(localContext1111111112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111119;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111110 = composerStartRestartGroup.consume(localContext1111111113);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111111110;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod11118 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod11118.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod11118;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection11118 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume111111111111111 = composerStartRestartGroup.consume(localLayoutDirection11118);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume111111111111111;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters11118 = (ThemeParameters) objRememberedValue;
                colors = themeParameters11118.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors11119 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters11118.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography11119 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters11118.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors11119, typography11119, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i11 = 1572864;
            i14 |= i11;
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext1111111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111111112 = composerStartRestartGroup.consume(localContext1111111114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume111111111111112;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext1111111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111111113 = composerStartRestartGroup.consume(localContext1111111115);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume111111111111113;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod11119 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod11119.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod11119;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection11119 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume111111111111114 = composerStartRestartGroup.consume(localLayoutDirection11119);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume111111111111114;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters11119 = (ThemeParameters) objRememberedValue;
            colors = themeParameters11119.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors111110 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters11119.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography111110 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters11119.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors111110, typography111110, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i14 |= 384;
        z7 = z2;
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 7168) == 0) {
                z8 = z3;
                if (composerStartRestartGroup.changed(z8)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i14 |= i6;
            }
            i7 = i2 & 16;
            if (i7 != 0) {
                if ((57344 & i) == 0) {
                    z9 = z4;
                    if (composerStartRestartGroup.changed(z9)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i14 |= i8;
                }
                i9 = i2 & 32;
                if (i9 != 0) {
                    if ((458752 & i) == 0) {
                        z10 = z5;
                        if (composerStartRestartGroup.changed(z10)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i14 |= i10;
                    }
                    if ((i2 & 64) != 0) {
                        if ((i & 3670016) == 0) {
                            if (composerStartRestartGroup.changed(function2)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (i13 == 1) {
                            i12 = i13;
                            if ((i14 & 2995931) != 599186) {
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup == null) {
                                return;
                            }
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer2, int i16) {
                                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                                }
                            });
                        }
                        i12 = i13;
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                CompositionLocal localContext1111111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111111111111115 = composerStartRestartGroup.consume(localContext1111111116);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111111111111115;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        } else {
                            if (i12 != 0) {
                                CompositionLocal localContext1111111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                                Object objConsume111111111111116 = composerStartRestartGroup.consume(localContext1111111117);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                context2 = (Context) objConsume111111111111116;
                                i14 &= -15;
                            } else {
                                context2 = context;
                            }
                            if (i15 != 0) {
                                z6 = true;
                            }
                            if (i3 != 0) {
                                z7 = true;
                            }
                            if (i5 != 0) {
                                z8 = true;
                            }
                            if (i7 != 0) {
                                z9 = false;
                            }
                            context3 = context2;
                            z11 = z6;
                            z12 = z7;
                            z13 = z8;
                            z14 = z9;
                            if (i9 != 0) {
                                z15 = false;
                            } else {
                                z15 = z10;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                        }
                        theme = context3.getTheme();
                        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                        if (!sThemeGetKeyMethodFetched) {
                            Method declaredMethod111110 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                            declaredMethod111110.setAccessible(true);
                            sThemeGetKeyMethod = declaredMethod111110;
                            sThemeGetKeyMethodFetched = true;
                        }
                        method = sThemeGetKeyMethod;
                        theme2 = null;
                        if (method != null) {
                            theme2 = method.invoke(theme, new Object[0]);
                        }
                        if (theme2 == null) {
                            theme2 = context3.getTheme();
                        }
                        CompositionLocal localLayoutDirection111110 = CompositionLocalsKt.getLocalLayoutDirection();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111117 = composerStartRestartGroup.consume(localLayoutDirection111110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (LayoutDirection) objConsume111111111111117;
                        composerStartRestartGroup.startReplaceableGroup(1157296644);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(theme2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        ThemeParameters themeParameters111110 = (ThemeParameters) objRememberedValue;
                        colors = themeParameters111110.getColors();
                        composerStartRestartGroup.startReplaceableGroup(-755929778);
                        if (colors == null) {
                            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                        }
                        Colors colors111111 = colors;
                        composerStartRestartGroup.endReplaceableGroup();
                        typography = themeParameters111110.getTypography();
                        composerStartRestartGroup.startReplaceableGroup(-755929713);
                        if (typography == null) {
                            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                        }
                        Typography typography111111 = typography;
                        composerStartRestartGroup.endReplaceableGroup();
                        shapes = themeParameters111110.getShapes();
                        if (shapes == null) {
                            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                        }
                        MaterialThemeKt.MaterialTheme(colors111111, typography111111, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                    }
                                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, 3072, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        context4 = context3;
                        z16 = z11;
                        z17 = z12;
                        z18 = z13;
                        z19 = z14;
                        z20 = z15;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i11 = 1572864;
                    i14 |= i11;
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext1111111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111111118 = composerStartRestartGroup.consume(localContext1111111118);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111111118;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext1111111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111111119 = composerStartRestartGroup.consume(localContext1111111119);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111111119;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod111111 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod111111.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod111111;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection111111 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111110 = composerStartRestartGroup.consume(localLayoutDirection111111);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111111111111110;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters111111 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters111111.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors111112 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters111111.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography111112 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters111111.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors111112, typography111112, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i14 |= 196608;
                z10 = z5;
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11111111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111111111 = composerStartRestartGroup.consume(localContext11111111110);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111111111;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11111111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111111112 = composerStartRestartGroup.consume(localContext11111111111);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111111112;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod111112 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod111112.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod111112;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection111112 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111113 = composerStartRestartGroup.consume(localLayoutDirection111112);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111111111111113;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters111112 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters111112.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors111113 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters111112.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography111113 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters111112.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors111113, typography111113, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111111114 = composerStartRestartGroup.consume(localContext11111111112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111111111114;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111111115 = composerStartRestartGroup.consume(localContext11111111113);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111111111115;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod111113 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod111113.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod111113;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection111113 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume1111111111111116 = composerStartRestartGroup.consume(localLayoutDirection111113);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume1111111111111116;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters111113 = (ThemeParameters) objRememberedValue;
                colors = themeParameters111113.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors111114 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters111113.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography111114 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters111113.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors111114, typography111114, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 24576;
            z9 = z4;
            i9 = i2 & 32;
            if (i9 != 0) {
                if ((458752 & i) == 0) {
                    z10 = z5;
                    if (composerStartRestartGroup.changed(z10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i14 |= i10;
                }
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext11111111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111111117 = composerStartRestartGroup.consume(localContext11111111114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111111117;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext11111111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume1111111111111118 = composerStartRestartGroup.consume(localContext11111111115);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume1111111111111118;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod111114 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod111114.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod111114;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection111114 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111119 = composerStartRestartGroup.consume(localLayoutDirection111114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume1111111111111119;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters111114 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters111114.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors111115 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters111114.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography111115 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters111114.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors111115, typography111115, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111111110 = composerStartRestartGroup.consume(localContext11111111116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111111110;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111111111 = composerStartRestartGroup.consume(localContext11111111117);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111111111;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod111115 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod111115.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod111115;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection111115 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111111112 = composerStartRestartGroup.consume(localLayoutDirection111115);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11111111111111112;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters111115 = (ThemeParameters) objRememberedValue;
                colors = themeParameters111115.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors111116 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters111115.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography111116 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters111115.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors111116, typography111116, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 196608;
            z10 = z5;
            if ((i2 & 64) != 0) {
                if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111111113 = composerStartRestartGroup.consume(localContext11111111118);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111111113;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext11111111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume11111111111111114 = composerStartRestartGroup.consume(localContext11111111119);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume11111111111111114;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod111116 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod111116.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod111116;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection111116 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111111115 = composerStartRestartGroup.consume(localLayoutDirection111116);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume11111111111111115;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters111116 = (ThemeParameters) objRememberedValue;
                colors = themeParameters111116.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors111117 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters111116.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography111117 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters111116.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors111117, typography111117, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i11 = 1572864;
            i14 |= i11;
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext111111111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11111111111111116 = composerStartRestartGroup.consume(localContext111111111110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume11111111111111116;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext111111111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume11111111111111117 = composerStartRestartGroup.consume(localContext111111111111);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume11111111111111117;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod111117 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod111117.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod111117;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection111117 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume11111111111111118 = composerStartRestartGroup.consume(localLayoutDirection111117);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume11111111111111118;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters111117 = (ThemeParameters) objRememberedValue;
            colors = themeParameters111117.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors111118 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters111117.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography111118 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters111117.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors111118, typography111118, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i14 |= 3072;
        z8 = z3;
        i7 = i2 & 16;
        if (i7 != 0) {
            if ((57344 & i) == 0) {
                z9 = z4;
                if (composerStartRestartGroup.changed(z9)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i14 |= i8;
            }
            i9 = i2 & 32;
            if (i9 != 0) {
                if ((458752 & i) == 0) {
                    z10 = z5;
                    if (composerStartRestartGroup.changed(z10)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i14 |= i10;
                }
                if ((i2 & 64) != 0) {
                    if ((i & 3670016) == 0) {
                        if (composerStartRestartGroup.changed(function2)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (i13 == 1) {
                        i12 = i13;
                        if ((i14 & 2995931) != 599186) {
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        }
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i16) {
                                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                            }
                        });
                    }
                    i12 = i13;
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            CompositionLocal localContext111111111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume11111111111111119 = composerStartRestartGroup.consume(localContext111111111112);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume11111111111111119;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    } else {
                        if (i12 != 0) {
                            CompositionLocal localContext111111111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                            Object objConsume111111111111111110 = composerStartRestartGroup.consume(localContext111111111113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context2 = (Context) objConsume111111111111111110;
                            i14 &= -15;
                        } else {
                            context2 = context;
                        }
                        if (i15 != 0) {
                            z6 = true;
                        }
                        if (i3 != 0) {
                            z7 = true;
                        }
                        if (i5 != 0) {
                            z8 = true;
                        }
                        if (i7 != 0) {
                            z9 = false;
                        }
                        context3 = context2;
                        z11 = z6;
                        z12 = z7;
                        z13 = z8;
                        z14 = z9;
                        if (i9 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                    }
                    theme = context3.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                    if (!sThemeGetKeyMethodFetched) {
                        Method declaredMethod111118 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                        declaredMethod111118.setAccessible(true);
                        sThemeGetKeyMethod = declaredMethod111118;
                        sThemeGetKeyMethodFetched = true;
                    }
                    method = sThemeGetKeyMethod;
                    theme2 = null;
                    if (method != null) {
                        theme2 = method.invoke(theme, new Object[0]);
                    }
                    if (theme2 == null) {
                        theme2 = context3.getTheme();
                    }
                    CompositionLocal localLayoutDirection111118 = CompositionLocalsKt.getLocalLayoutDirection();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111111111111 = composerStartRestartGroup.consume(localLayoutDirection111118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (LayoutDirection) objConsume111111111111111111;
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(theme2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    ThemeParameters themeParameters111118 = (ThemeParameters) objRememberedValue;
                    colors = themeParameters111118.getColors();
                    composerStartRestartGroup.startReplaceableGroup(-755929778);
                    if (colors == null) {
                        colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                    }
                    Colors colors111119 = colors;
                    composerStartRestartGroup.endReplaceableGroup();
                    typography = themeParameters111118.getTypography();
                    composerStartRestartGroup.startReplaceableGroup(-755929713);
                    if (typography == null) {
                        typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                    }
                    Typography typography111119 = typography;
                    composerStartRestartGroup.endReplaceableGroup();
                    shapes = themeParameters111118.getShapes();
                    if (shapes == null) {
                        shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                    MaterialThemeKt.MaterialTheme(colors111119, typography111119, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                                }
                                CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    context4 = context3;
                    z16 = z11;
                    z17 = z12;
                    z18 = z13;
                    z19 = z14;
                    z20 = z15;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i11 = 1572864;
                i14 |= i11;
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext111111111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111111112 = composerStartRestartGroup.consume(localContext111111111114);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111111111112;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext111111111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111111113 = composerStartRestartGroup.consume(localContext111111111115);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111111111113;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod111119 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod111119.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod111119;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection111119 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume111111111111111114 = composerStartRestartGroup.consume(localLayoutDirection111119);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume111111111111111114;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters111119 = (ThemeParameters) objRememberedValue;
                colors = themeParameters111119.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1111110 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters111119.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1111110 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters111119.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1111110, typography1111110, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i14 |= 196608;
            z10 = z5;
            if ((i2 & 64) != 0) {
                if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext111111111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111111115 = composerStartRestartGroup.consume(localContext111111111116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111111111115;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext111111111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume111111111111111116 = composerStartRestartGroup.consume(localContext111111111117);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume111111111111111116;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod1111110 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod1111110.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod1111110;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection1111110 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume111111111111111117 = composerStartRestartGroup.consume(localLayoutDirection1111110);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume111111111111111117;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters1111110 = (ThemeParameters) objRememberedValue;
                colors = themeParameters1111110.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1111111 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters1111110.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1111111 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters1111110.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1111111, typography1111111, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i11 = 1572864;
            i14 |= i11;
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext111111111118 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111111111118 = composerStartRestartGroup.consume(localContext111111111118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume111111111111111118;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext111111111119 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume111111111111111119 = composerStartRestartGroup.consume(localContext111111111119);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume111111111111111119;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod1111111 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod1111111.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod1111111;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection1111111 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume1111111111111111110 = composerStartRestartGroup.consume(localLayoutDirection1111111);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume1111111111111111110;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters1111111 = (ThemeParameters) objRememberedValue;
            colors = themeParameters1111111.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors1111112 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters1111111.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography1111112 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters1111111.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors1111112, typography1111112, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i14 |= 24576;
        z9 = z4;
        i9 = i2 & 32;
        if (i9 != 0) {
            if ((458752 & i) == 0) {
                z10 = z5;
                if (composerStartRestartGroup.changed(z10)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i14 |= i10;
            }
            if ((i2 & 64) != 0) {
                if ((i & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (i13 == 1) {
                    i12 = i13;
                    if ((i14 & 2995931) != 599186) {
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        return;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i16) {
                            MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                        }
                    });
                }
                i12 = i13;
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111111110 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111111111111 = composerStartRestartGroup.consume(localContext1111111111110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111111111111111;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                } else {
                    if (i12 != 0) {
                        CompositionLocal localContext1111111111111 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume1111111111111111112 = composerStartRestartGroup.consume(localContext1111111111111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context2 = (Context) objConsume1111111111111111112;
                        i14 &= -15;
                    } else {
                        context2 = context;
                    }
                    if (i15 != 0) {
                        z6 = true;
                    }
                    if (i3 != 0) {
                        z7 = true;
                    }
                    if (i5 != 0) {
                        z8 = true;
                    }
                    if (i7 != 0) {
                        z9 = false;
                    }
                    context3 = context2;
                    z11 = z6;
                    z12 = z7;
                    z13 = z8;
                    z14 = z9;
                    if (i9 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
                }
                theme = context3.getTheme();
                Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
                if (!sThemeGetKeyMethodFetched) {
                    Method declaredMethod1111112 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                    declaredMethod1111112.setAccessible(true);
                    sThemeGetKeyMethod = declaredMethod1111112;
                    sThemeGetKeyMethodFetched = true;
                }
                method = sThemeGetKeyMethod;
                theme2 = null;
                if (method != null) {
                    theme2 = method.invoke(theme, new Object[0]);
                }
                if (theme2 == null) {
                    theme2 = context3.getTheme();
                }
                CompositionLocal localLayoutDirection1111112 = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume1111111111111111113 = composerStartRestartGroup.consume(localLayoutDirection1111112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume1111111111111111113;
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme2);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters1111112 = (ThemeParameters) objRememberedValue;
                colors = themeParameters1111112.getColors();
                composerStartRestartGroup.startReplaceableGroup(-755929778);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors1111113 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters1111112.getTypography();
                composerStartRestartGroup.startReplaceableGroup(-755929713);
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                Typography typography1111113 = typography;
                composerStartRestartGroup.endReplaceableGroup();
                shapes = themeParameters1111112.getShapes();
                if (shapes == null) {
                    shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors1111113, typography1111113, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                context4 = context3;
                z16 = z11;
                z17 = z12;
                z18 = z13;
                z19 = z14;
                z20 = z15;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i11 = 1572864;
            i14 |= i11;
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext1111111111112 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111111114 = composerStartRestartGroup.consume(localContext1111111111112);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111111111111114;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext1111111111113 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111111115 = composerStartRestartGroup.consume(localContext1111111111113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111111111111115;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod1111113 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod1111113.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod1111113;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection1111113 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume1111111111111111116 = composerStartRestartGroup.consume(localLayoutDirection1111113);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume1111111111111111116;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters1111113 = (ThemeParameters) objRememberedValue;
            colors = themeParameters1111113.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors1111114 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters1111113.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography1111114 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters1111113.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors1111114, typography1111114, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i14 |= 196608;
        z10 = z5;
        if ((i2 & 64) != 0) {
            if ((i & 3670016) == 0) {
                if (composerStartRestartGroup.changed(function2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
            }
            if (i13 == 1) {
                i12 = i13;
                if ((i14 & 2995931) != 599186) {
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i16) {
                        MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                    }
                });
            }
            i12 = i13;
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    CompositionLocal localContext1111111111114 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111111117 = composerStartRestartGroup.consume(localContext1111111111114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111111111111117;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            } else {
                if (i12 != 0) {
                    CompositionLocal localContext1111111111115 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume1111111111111111118 = composerStartRestartGroup.consume(localContext1111111111115);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context2 = (Context) objConsume1111111111111111118;
                    i14 &= -15;
                } else {
                    context2 = context;
                }
                if (i15 != 0) {
                    z6 = true;
                }
                if (i3 != 0) {
                    z7 = true;
                }
                if (i5 != 0) {
                    z8 = true;
                }
                if (i7 != 0) {
                    z9 = false;
                }
                context3 = context2;
                z11 = z6;
                z12 = z7;
                z13 = z8;
                z14 = z9;
                if (i9 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
            }
            theme = context3.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
            if (!sThemeGetKeyMethodFetched) {
                Method declaredMethod1111114 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod1111114.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod1111114;
                sThemeGetKeyMethodFetched = true;
            }
            method = sThemeGetKeyMethod;
            theme2 = null;
            if (method != null) {
                theme2 = method.invoke(theme, new Object[0]);
            }
            if (theme2 == null) {
                theme2 = context3.getTheme();
            }
            CompositionLocal localLayoutDirection1111114 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
            Object objConsume1111111111111111119 = composerStartRestartGroup.consume(localLayoutDirection1111114);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume1111111111111111119;
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters1111114 = (ThemeParameters) objRememberedValue;
            colors = themeParameters1111114.getColors();
            composerStartRestartGroup.startReplaceableGroup(-755929778);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors1111115 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters1111114.getTypography();
            composerStartRestartGroup.startReplaceableGroup(-755929713);
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            Typography typography1111115 = typography;
            composerStartRestartGroup.endReplaceableGroup();
            shapes = themeParameters1111114.getShapes();
            if (shapes == null) {
                shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors1111115, typography1111115, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            context4 = context3;
            z16 = z11;
            z17 = z12;
            z18 = z13;
            z19 = z14;
            z20 = z15;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i11 = 1572864;
        i14 |= i11;
        if (i13 == 1) {
            i12 = i13;
            if ((i14 & 2995931) != 599186) {
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i16) {
                    MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
                }
            });
        }
        i12 = i13;
        composerStartRestartGroup.startDefaults();
        if ((i & 1) != 0) {
            if (i12 != 0) {
                CompositionLocal localContext1111111111116 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111111111110 = composerStartRestartGroup.consume(localContext1111111111116);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context2 = (Context) objConsume11111111111111111110;
                i14 &= -15;
            } else {
                context2 = context;
            }
            if (i15 != 0) {
                z6 = true;
            }
            if (i3 != 0) {
                z7 = true;
            }
            if (i5 != 0) {
                z8 = true;
            }
            if (i7 != 0) {
                z9 = false;
            }
            context3 = context2;
            z11 = z6;
            z12 = z7;
            z13 = z8;
            z14 = z9;
            if (i9 != 0) {
                z15 = false;
            } else {
                z15 = z10;
            }
        } else {
            if (i12 != 0) {
                CompositionLocal localContext1111111111117 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                Object objConsume11111111111111111111 = composerStartRestartGroup.consume(localContext1111111111117);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context2 = (Context) objConsume11111111111111111111;
                i14 &= -15;
            } else {
                context2 = context;
            }
            if (i15 != 0) {
                z6 = true;
            }
            if (i3 != 0) {
                z7 = true;
            }
            if (i5 != 0) {
                z8 = true;
            }
            if (i7 != 0) {
                z9 = false;
            }
            context3 = context2;
            z11 = z6;
            z12 = z7;
            z13 = z8;
            z14 = z9;
            if (i9 != 0) {
                z15 = false;
            } else {
                z15 = z10;
            }
        }
        composerStartRestartGroup.endDefaults();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1123331981, i14, -1, "com.google.android.material.composethemeadapter.MdcTheme (MdcTheme.kt:69)");
        }
        theme = context3.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "context.theme");
        if (!sThemeGetKeyMethodFetched) {
            Method declaredMethod1111115 = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
            declaredMethod1111115.setAccessible(true);
            sThemeGetKeyMethod = declaredMethod1111115;
            sThemeGetKeyMethodFetched = true;
        }
        method = sThemeGetKeyMethod;
        theme2 = null;
        if (method != null) {
            theme2 = method.invoke(theme, new Object[0]);
        }
        if (theme2 == null) {
            theme2 = context3.getTheme();
        }
        CompositionLocal localLayoutDirection1111115 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object objConsume11111111111111111112 = composerStartRestartGroup.consume(localLayoutDirection1111115);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        layoutDirection = (LayoutDirection) objConsume11111111111111111112;
        composerStartRestartGroup.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
        zChanged = composerStartRestartGroup.changed(theme2);
        objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (!zChanged) {
            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        } else {
            objRememberedValue = createMdcTheme$default(context3, layoutDirection, null, z11, z12, z13, z14, z15, 4, null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        ThemeParameters themeParameters1111115 = (ThemeParameters) objRememberedValue;
        colors = themeParameters1111115.getColors();
        composerStartRestartGroup.startReplaceableGroup(-755929778);
        if (colors == null) {
            colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
        }
        Colors colors1111116 = colors;
        composerStartRestartGroup.endReplaceableGroup();
        typography = themeParameters1111115.getTypography();
        composerStartRestartGroup.startReplaceableGroup(-755929713);
        if (typography == null) {
            typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
        }
        Typography typography1111116 = typography;
        composerStartRestartGroup.endReplaceableGroup();
        shapes = themeParameters1111115.getShapes();
        if (shapes == null) {
            shapes = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
        }
        MaterialThemeKt.MaterialTheme(colors1111116, typography1111116, shapes, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 901606457, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i16) {
                if ((i16 & 11) != 2 || !composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(901606457, i16, -1, "com.google.android.material.composethemeadapter.MdcTheme.<anonymous> (MdcTheme.kt:105)");
                    }
                    CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i14 >> 15) & 112) | 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer2.skipToGroupEnd();
            }
        }), composerStartRestartGroup, 3072, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        context4 = context3;
        z16 = z11;
        z17 = z12;
        z18 = z13;
        z19 = z14;
        z20 = z15;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.android.material.composethemeadapter.MdcTheme.MdcTheme.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i16) {
                MdcTheme.MdcTheme(context4, z16, z17, z18, z19, z20, function2, composer2, i | 1, i2);
            }
        });
    }

    public static /* synthetic */ ThemeParameters createMdcTheme$default(Context context, LayoutDirection layoutDirection, Density density, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        return createMdcTheme(context, layoutDirection, (i & 4) != 0 ? AndroidDensity_androidKt.Density(context) : density, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2, (i & 32) == 0 ? z3 : true, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? false : z5);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b7  */
    public static final ThemeParameters createMdcTheme(Context context, LayoutDirection layoutDirection, Density density, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Colors colors;
        Typography typographyMerge;
        Shapes shapes;
        FontFamily fontFamily;
        FontFamily fontFamily2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.styleable.ComposeThemeAdapterTheme);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ComposeThemeAdapterTheme)");
        if (!typedArrayObtainStyledAttributes.hasValue(R.styleable.ComposeThemeAdapterTheme_isMaterialTheme)) {
            throw new IllegalArgumentException("createMdcTheme requires the host context's theme to extend Theme.MaterialComponents".toString());
        }
        if (z) {
            long jM52getComposeColormxwnekA$default = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorPrimary, 0L, 2, null);
            long jM52getComposeColormxwnekA$default2 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorPrimaryVariant, 0L, 2, null);
            long jM52getComposeColormxwnekA$default3 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorOnPrimary, 0L, 2, null);
            long jM52getComposeColormxwnekA$default4 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorSecondary, 0L, 2, null);
            long jM52getComposeColormxwnekA$default5 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorSecondaryVariant, 0L, 2, null);
            long jM52getComposeColormxwnekA$default6 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorOnSecondary, 0L, 2, null);
            long jM52getComposeColormxwnekA$default7 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_android_colorBackground, 0L, 2, null);
            long jM52getComposeColormxwnekA$default8 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorOnBackground, 0L, 2, null);
            long jM52getComposeColormxwnekA$default9 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorSurface, 0L, 2, null);
            long jM52getComposeColormxwnekA$default10 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorOnSurface, 0L, 2, null);
            long jM52getComposeColormxwnekA$default11 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorError, 0L, 2, null);
            long jM52getComposeColormxwnekA$default12 = TypedArrayUtilsKt.m52getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_colorOnError, 0L, 2, null);
            if (typedArrayObtainStyledAttributes.getBoolean(R.styleable.ComposeThemeAdapterTheme_isLightTheme, true)) {
                colors = ColorsKt.lightColors-2qZNXz8(jM52getComposeColormxwnekA$default, jM52getComposeColormxwnekA$default2, jM52getComposeColormxwnekA$default4, jM52getComposeColormxwnekA$default5, jM52getComposeColormxwnekA$default7, jM52getComposeColormxwnekA$default9, jM52getComposeColormxwnekA$default11, jM52getComposeColormxwnekA$default3, jM52getComposeColormxwnekA$default6, jM52getComposeColormxwnekA$default8, jM52getComposeColormxwnekA$default10, jM52getComposeColormxwnekA$default12);
            } else {
                colors = ColorsKt.darkColors-2qZNXz8(jM52getComposeColormxwnekA$default, jM52getComposeColormxwnekA$default2, jM52getComposeColormxwnekA$default4, jM52getComposeColormxwnekA$default5, jM52getComposeColormxwnekA$default7, jM52getComposeColormxwnekA$default9, jM52getComposeColormxwnekA$default11, jM52getComposeColormxwnekA$default3, jM52getComposeColormxwnekA$default6, jM52getComposeColormxwnekA$default8, jM52getComposeColormxwnekA$default10, jM52getComposeColormxwnekA$default12);
            }
        } else {
            colors = null;
        }
        if (z2) {
            if (z5) {
                FontFamilyWithWeight fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_fontFamily);
                if (fontFamilyOrNull == null) {
                    fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_android_fontFamily);
                }
                if (fontFamilyOrNull != null) {
                    fontFamily = fontFamilyOrNull.getFontFamily();
                }
                if (fontFamily == null) {
                    fontFamily2 = (FontFamily) FontFamily.Companion.getDefault();
                } else {
                    fontFamily2 = fontFamily;
                }
                typographyMerge = TypographyKt.merge(new Typography(fontFamily2, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, 16382, (DefaultConstructorMarker) null), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline3), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline4), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline5), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline6), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceSubtitle1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceSubtitle2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceBody1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceBody2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceButton), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceCaption), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceOverline), z4, fontFamily));
            }
            fontFamily = null;
            if (fontFamily == null) {
                fontFamily2 = (FontFamily) FontFamily.Companion.getDefault();
            } else {
                fontFamily2 = fontFamily;
            }
            typographyMerge = TypographyKt.merge(new Typography(fontFamily2, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, 16382, (DefaultConstructorMarker) null), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline3), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline4), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline5), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceHeadline6), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceSubtitle1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceSubtitle2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceBody1), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceBody2), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceButton), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceCaption), z4, fontFamily), TypedArrayUtilsKt.textStyleFromTextAppearance(context, density, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_textAppearanceOverline), z4, fontFamily));
        } else {
            typographyMerge = null;
        }
        if (z3) {
            int resourceIdOrThrow = TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_shapeAppearanceSmallComponent);
            Shapes shapes2 = emptyShapes;
            shapes = new Shapes(TypedArrayUtilsKt.parseShapeAppearance(context, resourceIdOrThrow, shapes2.getSmall(), layoutDirection), TypedArrayUtilsKt.parseShapeAppearance(context, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_shapeAppearanceMediumComponent), shapes2.getMedium(), layoutDirection), TypedArrayUtilsKt.parseShapeAppearance(context, TypedArrayKt.getResourceIdOrThrow(typedArrayObtainStyledAttributes, R.styleable.ComposeThemeAdapterTheme_shapeAppearanceLargeComponent), shapes2.getLarge(), layoutDirection));
        } else {
            shapes = null;
        }
        ThemeParameters themeParameters = new ThemeParameters(colors, typographyMerge, shapes);
        typedArrayObtainStyledAttributes.recycle();
        return themeParameters;
    }

    private static final Object getKey(Resources.Theme theme) {
        if (!sThemeGetKeyMethodFetched) {
            try {
                Method declaredMethod = Resources.Theme.class.getDeclaredMethod("getKey", new Class[0]);
                declaredMethod.setAccessible(true);
                sThemeGetKeyMethod = declaredMethod;
            } catch (ReflectiveOperationException unused) {
            }
            sThemeGetKeyMethodFetched = true;
        }
        Method method = sThemeGetKeyMethod;
        Object objInvoke = null;
        if (method == null) {
            return null;
        }
        if (method != null) {
            try {
                objInvoke = method.invoke(theme, new Object[0]);
            } catch (ReflectiveOperationException unused2) {
                return Unit.INSTANCE;
            }
        }
        return objInvoke;
    }
}
