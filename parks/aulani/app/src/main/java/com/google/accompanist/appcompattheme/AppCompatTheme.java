package com.google.accompanist.appcompattheme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import androidx.compose.ui.text.TextStyle;
import com.google.android.exoplayer2.RendererCapabilities;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppCompatTheme.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aH\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001e\u0010\r\u001a\u00020\u000e*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"AppCompatTheme", "", "context", "Landroid/content/Context;", "readColors", "", "readTypography", "shapes", "Landroidx/compose/material/Shapes;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroid/content/Context;ZZLandroidx/compose/material/Shapes;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "createAppCompatTheme", "Lcom/google/accompanist/appcompattheme/ThemeParameters;", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AppCompatTheme {
    /* JADX WARN: Code duplicated, block: B:100:0x017e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00de  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x011a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0122  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:92:0x014a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:0x017d A[RETURN] */
    public static final void AppCompatTheme(Context context, boolean z, boolean z2, Shapes shapes, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        boolean z3;
        Shapes shapes2;
        int i3;
        boolean z4;
        boolean z5;
        boolean zChanged;
        Object objRememberedValue;
        Colors colors;
        Typography typography;
        final boolean z6;
        final boolean z7;
        final Shapes shapes3;
        final Context context2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1198302489);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppCompatTheme)P(1,2,3,4)");
        int i4 = i2 & 1;
        final int i5 = i4 != 0 ? i | 2 : i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i & 112) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 896) == 0) {
                z3 = z2;
                i5 |= composerStartRestartGroup.changed(z3) ? 256 : 128;
            }
            if ((i & 7168) == 0) {
                if ((i2 & 8) == 0) {
                    shapes2 = shapes;
                    int i8 = composerStartRestartGroup.changed(shapes2) ? 2048 : 1024;
                    i5 |= i8;
                } else {
                    shapes2 = shapes;
                }
                i5 |= i8;
            } else {
                shapes2 = shapes;
            }
            if ((i2 & 16) != 0) {
                i5 |= 24576;
            } else if ((57344 & i) == 0) {
                if (composerStartRestartGroup.changed(function2)) {
                    i3 = 16384;
                } else {
                    i3 = 8192;
                }
                i5 |= i3;
            }
            if (i4 == 1 || (46811 & i5) != 9362 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i4 != 0) {
                        CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context = (Context) objConsume;
                        i5 &= -15;
                    }
                    if (i6 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i7 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                        shapes2 = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if (i4 != 0) {
                        i5 &= -15;
                    }
                    if ((i2 & 8) != 0) {
                        i5 &= -7169;
                    }
                    z4 = z;
                }
                z5 = z3;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
                }
                Resources.Theme theme = context.getTheme();
                composerStartRestartGroup.startReplaceableGroup(1157296644);
                ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(theme);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = createAppCompatTheme(context, z4, z5);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                ThemeParameters themeParameters = (ThemeParameters) objRememberedValue;
                colors = themeParameters.getColors();
                composerStartRestartGroup.startReplaceableGroup(1804679037);
                if (colors == null) {
                    colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
                }
                Colors colors2 = colors;
                composerStartRestartGroup.endReplaceableGroup();
                typography = themeParameters.getTypography();
                if (typography == null) {
                    typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
                }
                MaterialThemeKt.MaterialTheme(colors2, typography, shapes2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2029017619, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i9) {
                        if ((i9 & 11) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2029017619, i9, -1, "com.google.accompanist.appcompattheme.AppCompatTheme.<anonymous> (AppCompatTheme.kt:117)");
                            }
                            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i5 >> 9) & 112) | 8);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i5 >> 3) & 896) | 3072, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z6 = z5;
                z7 = z4;
                shapes3 = shapes2;
                context2 = context;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z7 = z;
                z6 = z3;
                context2 = context;
                shapes3 = shapes2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    AppCompatTheme.AppCompatTheme(context2, z7, z6, shapes3, function2, composer2, i | 1, i2);
                }
            });
        }
        i5 |= RendererCapabilities.MODE_SUPPORT_MASK;
        z3 = z2;
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                shapes2 = shapes;
                if (composerStartRestartGroup.changed(shapes2)) {
                }
                i5 |= i8;
            } else {
                shapes2 = shapes;
            }
            i5 |= i8;
        } else {
            shapes2 = shapes;
        }
        if ((i2 & 16) != 0) {
            i5 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerStartRestartGroup.changed(function2)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            i5 |= i3;
        }
        if (i4 == 1) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    CompositionLocal localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume2;
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    shapes2 = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
            } else {
                if (i4 != 0) {
                    CompositionLocal localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume3;
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    shapes2 = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
            }
            z5 = z3;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme2 = context.getTheme();
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme2);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createAppCompatTheme(context, z4, z5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createAppCompatTheme(context, z4, z5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters2 = (ThemeParameters) objRememberedValue;
            colors = themeParameters2.getColors();
            composerStartRestartGroup.startReplaceableGroup(1804679037);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors3 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters2.getTypography();
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors3, typography, shapes2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2029017619, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    if ((i9 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029017619, i9, -1, "com.google.accompanist.appcompattheme.AppCompatTheme.<anonymous> (AppCompatTheme.kt:117)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i5 >> 9) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, ((i5 >> 3) & 896) | 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z5;
            z7 = z4;
            shapes3 = shapes2;
            context2 = context;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    CompositionLocal localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume4;
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    shapes2 = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
            } else {
                if (i4 != 0) {
                    CompositionLocal localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "C:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume5;
                    i5 &= -15;
                }
                if (i6 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i7 != 0) {
                    z3 = true;
                }
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    shapes2 = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 8);
                }
            }
            z5 = z3;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1198302489, i5, -1, "com.google.accompanist.appcompattheme.AppCompatTheme (AppCompatTheme.kt:99)");
            }
            Resources.Theme theme3 = context.getTheme();
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(theme3);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = createAppCompatTheme(context, z4, z5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = createAppCompatTheme(context, z4, z5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            ThemeParameters themeParameters3 = (ThemeParameters) objRememberedValue;
            colors = themeParameters3.getColors();
            composerStartRestartGroup.startReplaceableGroup(1804679037);
            if (colors == null) {
                colors = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 8);
            }
            Colors colors4 = colors;
            composerStartRestartGroup.endReplaceableGroup();
            typography = themeParameters3.getTypography();
            if (typography == null) {
                typography = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 8);
            }
            MaterialThemeKt.MaterialTheme(colors4, typography, shapes2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2029017619, true, new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i9) {
                    if ((i9 & 11) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2029017619, i9, -1, "com.google.accompanist.appcompattheme.AppCompatTheme.<anonymous> (AppCompatTheme.kt:117)");
                        }
                        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(MaterialTheme.INSTANCE.getColors(composer2, 8).getOnBackground-0d7_KjU()))}, function2, composer2, ((i5 >> 9) & 112) | 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, ((i5 >> 3) & 896) | 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z6 = z5;
            z7 = z4;
            shapes3 = shapes2;
            context2 = context;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i9) {
                AppCompatTheme.AppCompatTheme(context2, z7, z6, shapes3, function2, composer2, i | 1, i2);
            }
        });
    }

    public static /* synthetic */ ThemeParameters createAppCompatTheme$default(Context context, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return createAppCompatTheme(context, z, z2);
    }

    public static final ThemeParameters createAppCompatTheme(Context context, boolean z, boolean z2) {
        Colors colors;
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.styleable.AppCompatThemeAdapterTheme);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(R…pCompatThemeAdapterTheme)");
        if (!typedArrayObtainStyledAttributes.hasValue(R.styleable.AppCompatThemeAdapterTheme_windowActionBar)) {
            throw new IllegalArgumentException("createAppCompatTheme requires the host context's theme to extend Theme.AppCompat".toString());
        }
        Typography typography = null;
        if (z) {
            Colors colors2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppCompatThemeAdapterTheme_isLightTheme, true) ? ColorsKt.lightColors-2qZNXz8$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null) : ColorsKt.darkColors-2qZNXz8$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, (Object) null);
            long jM189getComposeColormxwnekA$default = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorPrimary, 0L, 2, null);
            long jM189getComposeColormxwnekA$default2 = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorPrimaryDark, 0L, 2, null);
            long jM186calculateOnColor8_81llA = ColorKt.m186calculateOnColor8_81llA(jM189getComposeColormxwnekA$default);
            long jM189getComposeColormxwnekA$default3 = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorAccent, 0L, 2, null);
            long jM186calculateOnColor8_81llA2 = ColorKt.m186calculateOnColor8_81llA(jM189getComposeColormxwnekA$default3);
            long jM189getComposeColormxwnekA$default4 = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_textColorPrimary, 0L, 2, null);
            long j = !Color.equals-impl0(jM189getComposeColormxwnekA$default4, Color.Companion.getUnspecified-0d7_KjU()) ? Color.copy-wmQWz5c$default(jM189getComposeColormxwnekA$default4, 1.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : jM189getComposeColormxwnekA$default4;
            long j2 = colors2.getSurface-0d7_KjU();
            long jM187calculateOnColorWithTextColorPrimaryOWjLjI = ColorKt.m187calculateOnColorWithTextColorPrimaryOWjLjI(j2, j);
            long jM189getComposeColormxwnekA$default5 = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_colorBackground, 0L, 2, null);
            long jM187calculateOnColorWithTextColorPrimaryOWjLjI2 = ColorKt.m187calculateOnColorWithTextColorPrimaryOWjLjI(jM189getComposeColormxwnekA$default5, j);
            long jM189getComposeColormxwnekA$default6 = TypedArrayUtilsKt.m189getComposeColormxwnekA$default(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorError, 0L, 2, null);
            colors = Colors.copy-pvPzIIM$default(colors2, jM189getComposeColormxwnekA$default, jM189getComposeColormxwnekA$default2, jM189getComposeColormxwnekA$default3, jM189getComposeColormxwnekA$default3, jM189getComposeColormxwnekA$default5, j2, jM189getComposeColormxwnekA$default6, jM186calculateOnColor8_81llA, jM186calculateOnColor8_81llA2, jM187calculateOnColorWithTextColorPrimaryOWjLjI2, jM187calculateOnColorWithTextColorPrimaryOWjLjI, ColorKt.m186calculateOnColor8_81llA(jM189getComposeColormxwnekA$default6), false, 4096, (Object) null);
        } else {
            colors = null;
        }
        if (z2) {
            FontFamilyWithWeight fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_fontFamily);
            if (fontFamilyOrNull == null) {
                fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(typedArrayObtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_fontFamily);
            }
            if (fontFamilyOrNull != null) {
                typography = new Typography(fontFamilyOrNull.getFontFamily(), (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, (TextStyle) null, 16382, (DefaultConstructorMarker) null);
            }
        }
        ThemeParameters themeParameters = new ThemeParameters(colors, typography);
        typedArrayObtainStyledAttributes.recycle();
        return themeParameters;
    }
}
