package com.adobe.marketing.mobile.aepcomposeui.components;

import android.graphics.Bitmap;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepAsyncImage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"AepAsyncImage", "", "image", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "onSuccess", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onError", "", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepAsyncImageKt {
    /* JADX WARN: Code duplicated, block: B:101:0x020d  */
    /* JADX WARN: Code duplicated, block: B:103:0x021b  */
    /* JADX WARN: Code duplicated, block: B:105:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x028a  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[LOOP:0: B:77:0x0143->B:79:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0156  */
    /* JADX WARN: Code duplicated, block: B:86:0x0164  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e8  */
    public static final void AepAsyncImage(final AepImage aepImage, AepImageStyle aepImageStyle, Function1<? super Bitmap, Unit> function1, Function1<? super Throwable, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super Bitmap, Unit> function3;
        int i4;
        Function1<? super Throwable, Unit> function4;
        int i5;
        AepImageStyle aepImageStyle2;
        AnonymousClass1 anonymousClass1;
        Function1<? super Throwable, Unit> function5;
        final AepImageStyle aepImageStyle3;
        String url;
        String str;
        Object objRememberedValue;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        Object[] objArr;
        int i6;
        boolean zChanged;
        AepAsyncImageKt$AepAsyncImage$3$1 aepAsyncImageKt$AepAsyncImage$3$1;
        Bitmap bitmapAepAsyncImage$lambda$1;
        final Function1<? super Bitmap, Unit> function6;
        final Function1<? super Throwable, Unit> function7;
        Modifier modifier;
        int currentCompositeKeyHash;
        Function0 constructor;
        Composer composer2;
        Function2 setCompositeKeyHash;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(aepImage, "image");
        Composer composerStartRestartGroup = composer.startRestartGroup(-466579987);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(aepImage) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 896) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if (i7 == 2 || (i3 & 5851) != 1170 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i7 != 0) {
                            aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                        } else {
                            aepImageStyle2 = aepImageStyle;
                        }
                        if (i8 != 0) {
                            anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                                public final void invoke(Bitmap bitmap) {
                                    Intrinsics.checkNotNullParameter(bitmap, "it");
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Bitmap) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            anonymousClass1 = function3;
                        }
                        if (i4 != 0) {
                            function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                                public final void invoke(Throwable th) {
                                    Intrinsics.checkNotNullParameter(th, "it");
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((Throwable) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function5 = function4;
                        }
                        aepImageStyle3 = aepImageStyle2;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        aepImageStyle3 = aepImageStyle;
                        anonymousClass1 = function3;
                        function5 = function4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
                    }
                    if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) || aepImage.getDarkUrl() == null) {
                        url = aepImage.getUrl();
                    } else {
                        url = aepImage.getDarkUrl();
                    }
                    str = url;
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableState = (MutableState) objRememberedValue;
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableState2 = (MutableState) objRememberedValue2;
                    objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
                    composerStartRestartGroup.startReplaceableGroup(-568225417);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                    zChanged = false;
                    for (i6 = 0; i6 < 5; i6++) {
                        zChanged |= composerStartRestartGroup.changed(objArr[i6]);
                    }
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                        composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                    } else {
                        aepAsyncImageKt$AepAsyncImage$3$1 = objRememberedValue3;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
                    if (AepAsyncImage$lambda$4(mutableState2)) {
                        composerStartRestartGroup.startReplaceableGroup(1428167579);
                        modifier = aepImageStyle3.getModifier();
                        if (modifier == null) {
                            modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                        }
                        Alignment center = Alignment.Companion.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        constructor = ComposeUiNode.Companion.getConstructor();
                        Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composer2 = Updater.constructor-impl(composerStartRestartGroup);
                        Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1428167997);
                        bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                        if (bitmapAepAsyncImage$lambda$1 != null) {
                            AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function6 = anonymousClass1;
                    function7 = function5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    aepImageStyle3 = aepImageStyle;
                    function6 = function3;
                    function7 = function4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i9) {
                        AepAsyncImageKt.AepAsyncImage(aepImage, aepImageStyle3, function6, function7, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
            i3 |= 3072;
            function4 = function2;
            if (i7 == 2) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                } else {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
                }
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    url = aepImage.getUrl();
                } else {
                    url = aepImage.getUrl();
                }
                str = url;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState2 = (MutableState) objRememberedValue2;
                objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
                composerStartRestartGroup.startReplaceableGroup(-568225417);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = false;
                while (i6 < 5) {
                    zChanged |= composerStartRestartGroup.changed(objArr[i6]);
                }
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                } else {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
                if (AepAsyncImage$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceableGroup(1428167579);
                    modifier = aepImageStyle3.getModifier();
                    if (modifier == null) {
                        modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                    }
                    Alignment center2 = Alignment.Companion.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1428167997);
                    bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                    if (bitmapAepAsyncImage$lambda$1 != null) {
                        AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = anonymousClass1;
                function7 = function5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                } else {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
                }
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    url = aepImage.getUrl();
                } else {
                    url = aepImage.getUrl();
                }
                str = url;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState2 = (MutableState) objRememberedValue2;
                objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
                composerStartRestartGroup.startReplaceableGroup(-568225417);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = false;
                while (i6 < 5) {
                    zChanged |= composerStartRestartGroup.changed(objArr[i6]);
                }
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                } else {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
                if (AepAsyncImage$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceableGroup(1428167579);
                    modifier = aepImageStyle3.getModifier();
                    if (modifier == null) {
                        modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                    }
                    Alignment center3 = Alignment.Companion.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center3, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1428167997);
                    bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                    if (bitmapAepAsyncImage$lambda$1 != null) {
                        AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = anonymousClass1;
                function7 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    AepAsyncImageKt.AepAsyncImage(aepImage, aepImageStyle3, function6, function7, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if (i7 == 2) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                } else {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
                }
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    url = aepImage.getUrl();
                } else {
                    url = aepImage.getUrl();
                }
                str = url;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState2 = (MutableState) objRememberedValue2;
                objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
                composerStartRestartGroup.startReplaceableGroup(-568225417);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = false;
                while (i6 < 5) {
                    zChanged |= composerStartRestartGroup.changed(objArr[i6]);
                }
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                } else {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
                if (AepAsyncImage$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceableGroup(1428167579);
                    modifier = aepImageStyle3.getModifier();
                    if (modifier == null) {
                        modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                    }
                    Alignment center4 = Alignment.Companion.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(center4, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1428167997);
                    bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                    if (bitmapAepAsyncImage$lambda$1 != null) {
                        AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = anonymousClass1;
                function7 = function5;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                } else {
                    if (i7 != 0) {
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                    }
                    if (i8 != 0) {
                        anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                            public final void invoke(Bitmap bitmap) {
                                Intrinsics.checkNotNullParameter(bitmap, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Bitmap) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        anonymousClass1 = function3;
                    }
                    if (i4 != 0) {
                        function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                            public final void invoke(Throwable th) {
                                Intrinsics.checkNotNullParameter(th, "it");
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Throwable) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function5 = function4;
                    }
                    aepImageStyle3 = aepImageStyle2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
                }
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    url = aepImage.getUrl();
                } else {
                    url = aepImage.getUrl();
                }
                str = url;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState = (MutableState) objRememberedValue;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                mutableState2 = (MutableState) objRememberedValue2;
                objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
                composerStartRestartGroup.startReplaceableGroup(-568225417);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
                zChanged = false;
                while (i6 < 5) {
                    zChanged |= composerStartRestartGroup.changed(objArr[i6]);
                }
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                } else {
                    aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                    composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
                }
                composerStartRestartGroup.endReplaceableGroup();
                EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
                if (AepAsyncImage$lambda$4(mutableState2)) {
                    composerStartRestartGroup.startReplaceableGroup(1428167579);
                    modifier = aepImageStyle3.getModifier();
                    if (modifier == null) {
                        modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                    }
                    Alignment center5 = Alignment.Companion.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = BoxKt.rememberBoxMeasurePolicy(center5, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer2.getInserting()) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1428167997);
                    bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                    if (bitmapAepAsyncImage$lambda$1 != null) {
                        AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function6 = anonymousClass1;
                function7 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i9) {
                    AepAsyncImageKt.AepAsyncImage(aepImage, aepImageStyle3, function6, function7, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
        i3 |= 3072;
        function4 = function2;
        if (i7 == 2) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                }
                if (i8 != 0) {
                    anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                        public final void invoke(Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(bitmap, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Bitmap) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    anonymousClass1 = function3;
                }
                if (i4 != 0) {
                    function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                        public final void invoke(Throwable th) {
                            Intrinsics.checkNotNullParameter(th, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Throwable) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function5 = function4;
                }
                aepImageStyle3 = aepImageStyle2;
            } else {
                if (i7 != 0) {
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                }
                if (i8 != 0) {
                    anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                        public final void invoke(Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(bitmap, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Bitmap) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    anonymousClass1 = function3;
                }
                if (i4 != 0) {
                    function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                        public final void invoke(Throwable th) {
                            Intrinsics.checkNotNullParameter(th, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Throwable) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function5 = function4;
                }
                aepImageStyle3 = aepImageStyle2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
            }
            if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                url = aepImage.getUrl();
            } else {
                url = aepImage.getUrl();
            }
            str = url;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            mutableState2 = (MutableState) objRememberedValue2;
            objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
            composerStartRestartGroup.startReplaceableGroup(-568225417);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            zChanged = false;
            while (i6 < 5) {
                zChanged |= composerStartRestartGroup.changed(objArr[i6]);
            }
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
            } else {
                aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
            }
            composerStartRestartGroup.endReplaceableGroup();
            EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
            if (AepAsyncImage$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceableGroup(1428167579);
                modifier = aepImageStyle3.getModifier();
                if (modifier == null) {
                    modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                }
                Alignment center6 = Alignment.Companion.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = BoxKt.rememberBoxMeasurePolicy(center6, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.Companion.getConstructor();
                Function3 function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1428167997);
                bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                if (bitmapAepAsyncImage$lambda$1 != null) {
                    AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                }
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = anonymousClass1;
            function7 = function5;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                }
                if (i8 != 0) {
                    anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                        public final void invoke(Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(bitmap, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Bitmap) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    anonymousClass1 = function3;
                }
                if (i4 != 0) {
                    function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                        public final void invoke(Throwable th) {
                            Intrinsics.checkNotNullParameter(th, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Throwable) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function5 = function4;
                }
                aepImageStyle3 = aepImageStyle2;
            } else {
                if (i7 != 0) {
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                }
                if (i8 != 0) {
                    anonymousClass1 = new Function1<Bitmap, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.1
                        public final void invoke(Bitmap bitmap) {
                            Intrinsics.checkNotNullParameter(bitmap, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Bitmap) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    anonymousClass1 = function3;
                }
                if (i4 != 0) {
                    function5 = new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.2
                        public final void invoke(Throwable th) {
                            Intrinsics.checkNotNullParameter(th, "it");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((Throwable) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function5 = function4;
                }
                aepImageStyle3 = aepImageStyle2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466579987, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImage (AepAsyncImage.kt:45)");
            }
            if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                url = aepImage.getUrl();
            } else {
                url = aepImage.getUrl();
            }
            str = url;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            mutableState2 = (MutableState) objRememberedValue2;
            objArr = new Object[]{str, mutableState2, mutableState, anonymousClass1, function5};
            composerStartRestartGroup.startReplaceableGroup(-568225417);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            zChanged = false;
            while (i6 < 5) {
                zChanged |= composerStartRestartGroup.changed(objArr[i6]);
            }
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
            } else {
                aepAsyncImageKt$AepAsyncImage$3$1 = new AepAsyncImageKt$AepAsyncImage$3$1(str, mutableState2, anonymousClass1, mutableState, function5, null);
                composerStartRestartGroup.updateRememberedValue(aepAsyncImageKt$AepAsyncImage$3$1);
            }
            composerStartRestartGroup.endReplaceableGroup();
            EffectsKt.LaunchedEffect(str, (Function2) aepAsyncImageKt$AepAsyncImage$3$1, composerStartRestartGroup, 64);
            if (AepAsyncImage$lambda$4(mutableState2)) {
                composerStartRestartGroup.startReplaceableGroup(1428167579);
                modifier = aepImageStyle3.getModifier();
                if (modifier == null) {
                    modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100));
                }
                Alignment center7 = Alignment.Companion.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy7 = BoxKt.rememberBoxMeasurePolicy(center7, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.Companion.getConstructor();
                Function3 function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyRememberBoxMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer2.getInserting()) {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf7.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composerStartRestartGroup, 390, 26);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1428167997);
                bitmapAepAsyncImage$lambda$1 = AepAsyncImage$lambda$1(mutableState);
                if (bitmapAepAsyncImage$lambda$1 != null) {
                    AepImageKt.AepImage(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapAepAsyncImage$lambda$1), 0L, 0L, 6, (DefaultConstructorMarker) null), aepImageStyle3, composerStartRestartGroup, 72, 0);
                }
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function6 = anonymousClass1;
            function7 = function5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i9) {
                AepAsyncImageKt.AepAsyncImage(aepImage, aepImageStyle3, function6, function7, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }

    private static final Bitmap AepAsyncImage$lambda$1(MutableState<Bitmap> mutableState) {
        return (Bitmap) ((State) mutableState).getValue();
    }

    private static final boolean AepAsyncImage$lambda$4(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AepAsyncImage$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }
}
