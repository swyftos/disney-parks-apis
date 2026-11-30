package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: rememberLottieComposition.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\n\u001a+\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\r\u001aG\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a2\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\u001a\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0002\u001a\"\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002\u001a*\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002\u001a\u008e\u0001\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00012H\b\u0002\u0010 \u001aB\b\u0001\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110&¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b('\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160(\u0012\u0006\u0012\u0004\u0018\u00010)0!H\u0007ø\u0001\u0000¢\u0006\u0002\u0010*\u001a\u001a\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0001H\u0002\u001a!\u0010/\u001a\u0002H0\"\u0004\b\u0000\u00100*\b\u0012\u0004\u0012\u0002H00\u0014H\u0082@ø\u0001\u0000¢\u0006\u0002\u00101\u001a\f\u00102\u001a\u00020\u0001*\u00020\u0001H\u0002\u001a\u0010\u00103\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"DefaultCacheKey", "", "loadFontsFromAssets", "", "context", "Landroid/content/Context;", "composition", "Lcom/airbnb/lottie/LottieComposition;", "fontAssetsFolder", "fontFileExtension", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieComposition;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadImagesFromAssets", "imageAssetsFolder", "(Landroid/content/Context;Lcom/airbnb/lottie/LottieComposition;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottieComposition", "spec", "Lcom/airbnb/lottie/compose/LottieCompositionSpec;", "cacheKey", "(Landroid/content/Context;Lcom/airbnb/lottie/compose/LottieCompositionSpec;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lottieTask", "Lcom/airbnb/lottie/LottieTask;", "isWarmingCache", "", "maybeDecodeBase64Image", "asset", "Lcom/airbnb/lottie/LottieImageAsset;", "maybeLoadImageFromAsset", "maybeLoadTypefaceFromAssets", "font", "Lcom/airbnb/lottie/model/Font;", "rememberLottieComposition", "Lcom/airbnb/lottie/compose/LottieCompositionResult;", "onRetry", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "failCount", "", "previousException", "Lkotlin/coroutines/Continuation;", "", "(Lcom/airbnb/lottie/compose/LottieCompositionSpec;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Lcom/airbnb/lottie/compose/LottieCompositionResult;", "typefaceForStyle", "Landroid/graphics/Typeface;", "typeface", "style", "await", "T", "(Lcom/airbnb/lottie/LottieTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureLeadingPeriod", "ensureTrailingSlash", "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class RememberLottieCompositionKt {
    private static final String DefaultCacheKey = "__LottieInternalDefaultCacheKey__";

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RememberLottieCompositionKt$lottieComposition$1, reason: invalid class name */
    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt", f = "rememberLottieComposition.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {125, 126, SignalFilter.MAX_RSSI}, m = "lottieComposition", n = {"context", "imageAssetsFolder", "fontAssetsFolder", "fontFileExtension", "context", "fontAssetsFolder", "fontFileExtension", "composition", "composition"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RememberLottieCompositionKt.lottieComposition(null, null, null, null, null, null, (Continuation) this);
        }
    }

    public static final LottieCompositionResult rememberLottieComposition(LottieCompositionSpec lottieCompositionSpec, String str, String str2, String str3, String str4, Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(lottieCompositionSpec, "spec");
        composer.startReplaceableGroup(1388713460);
        ComposerKt.sourceInformation(composer, "C(rememberLottieComposition)P(5,3,1,2)");
        String str5 = (i2 & 2) != 0 ? null : str;
        if ((i2 & 4) != 0) {
            str2 = "fonts/";
        }
        String str6 = str2;
        String str7 = (i2 & 8) != 0 ? ".ttf" : str3;
        String str8 = (i2 & 16) != 0 ? DefaultCacheKey : str4;
        Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> c00701 = (i2 & 32) != 0 ? new C00701(null) : function3;
        CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        int i3 = i & 14;
        composer.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(lottieCompositionSpec);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf$default(new LottieCompositionResultImpl(), (SnapshotMutationPolicy) null, 2, (Object) null);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        MutableState mutableState = (MutableState) objRememberedValue;
        int i4 = i3 | ((i >> 9) & 112);
        composer.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(composer, "C(remember)P(1,2):Composables.kt#9igjgp");
        boolean zChanged2 = composer.changed(lottieCompositionSpec) | composer.changed(str8);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            composer.updateRememberedValue(lottieTask(context, lottieCompositionSpec, str8, true));
        }
        composer.endReplaceableGroup();
        EffectsKt.LaunchedEffect(lottieCompositionSpec, str8, new AnonymousClass3(c00701, context, lottieCompositionSpec, str5, str6, str7, str8, mutableState, null), composer, i4);
        LottieCompositionResultImpl lottieCompositionResultImplM281rememberLottieComposition$lambda1 = m281rememberLottieComposition$lambda1(mutableState);
        composer.endReplaceableGroup();
        return lottieCompositionResultImplM281rememberLottieComposition$lambda1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: rememberLottieComposition$lambda-1, reason: not valid java name */
    public static final LottieCompositionResultImpl m281rememberLottieComposition$lambda1(MutableState<LottieCompositionResultImpl> mutableState) {
        return (LottieCompositionResultImpl) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object lottieComposition(Context context, LottieCompositionSpec lottieCompositionSpec, String str, String str2, String str3, String str4, Continuation<? super LottieComposition> continuation) throws NoWhenBranchMatchedException, FileNotFoundException {
        AnonymousClass1 anonymousClass1;
        String str5;
        Context context2;
        LottieComposition lottieComposition;
        String str6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwait);
            LottieTask<LottieComposition> lottieTask = lottieTask(context, lottieCompositionSpec, str4, false);
            if (lottieTask == null) {
                throw new IllegalArgumentException(("Unable to create parsing task for " + lottieCompositionSpec + '.').toString());
            }
            anonymousClass1.L$0 = context;
            anonymousClass1.L$1 = str;
            anonymousClass1.L$2 = str2;
            anonymousClass1.L$3 = str3;
            anonymousClass1.label = 1;
            objAwait = await(lottieTask, anonymousClass1);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            str3 = (String) anonymousClass1.L$3;
            str2 = (String) anonymousClass1.L$2;
            str = (String) anonymousClass1.L$1;
            context = (Context) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwait);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LottieComposition lottieComposition2 = (LottieComposition) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwait);
                return lottieComposition2;
            }
            lottieComposition = (LottieComposition) anonymousClass1.L$3;
            str6 = (String) anonymousClass1.L$2;
            str5 = (String) anonymousClass1.L$1;
            context2 = (Context) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAwait);
        }
        anonymousClass1.L$0 = lottieComposition;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 3;
        if (loadFontsFromAssets(context2, lottieComposition, str5, str6, anonymousClass1) != coroutine_suspended) {
            return coroutine_suspended;
        }
        return lottieComposition;
        LottieComposition lottieComposition3 = (LottieComposition) objAwait;
        anonymousClass1.L$0 = context;
        anonymousClass1.L$1 = str2;
        anonymousClass1.L$2 = str3;
        anonymousClass1.L$3 = lottieComposition3;
        anonymousClass1.label = 2;
        if (loadImagesFromAssets(context, lottieComposition3, str, anonymousClass1) != coroutine_suspended) {
            str5 = str2;
            context2 = context;
            lottieComposition = lottieComposition3;
            str6 = str3;
            anonymousClass1.L$0 = lottieComposition;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = 3;
            if (loadFontsFromAssets(context2, lottieComposition, str5, str6, anonymousClass1) != coroutine_suspended) {
                return lottieComposition;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final LottieTask<LottieComposition> lottieTask(Context context, LottieCompositionSpec lottieCompositionSpec, String str, boolean z) throws NoWhenBranchMatchedException, FileNotFoundException {
        if (lottieCompositionSpec instanceof LottieCompositionSpec.RawRes) {
            if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                return LottieCompositionFactory.fromRawRes(context, ((LottieCompositionSpec.RawRes) lottieCompositionSpec).m270unboximpl());
            }
            return LottieCompositionFactory.fromRawRes(context, ((LottieCompositionSpec.RawRes) lottieCompositionSpec).m270unboximpl(), str);
        }
        if (lottieCompositionSpec instanceof LottieCompositionSpec.Url) {
            if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                return LottieCompositionFactory.fromUrl(context, ((LottieCompositionSpec.Url) lottieCompositionSpec).m277unboximpl());
            }
            return LottieCompositionFactory.fromUrl(context, ((LottieCompositionSpec.Url) lottieCompositionSpec).m277unboximpl(), str);
        }
        if (lottieCompositionSpec instanceof LottieCompositionSpec.File) {
            if (z) {
                return null;
            }
            LottieCompositionSpec.File file = (LottieCompositionSpec.File) lottieCompositionSpec;
            FileInputStream fileInputStream = new FileInputStream(file.m256unboximpl());
            if (StringsKt.endsWith$default(file.m256unboximpl(), "zip", false, 2, (Object) null)) {
                ZipInputStream zipInputStream = new ZipInputStream(fileInputStream);
                if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                    str = file.m256unboximpl();
                }
                return LottieCompositionFactory.fromZipStream(zipInputStream, str);
            }
            FileInputStream fileInputStream2 = fileInputStream;
            if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                str = file.m256unboximpl();
            }
            return LottieCompositionFactory.fromJsonInputStream(fileInputStream2, str);
        }
        if (lottieCompositionSpec instanceof LottieCompositionSpec.Asset) {
            if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                return LottieCompositionFactory.fromAsset(context, ((LottieCompositionSpec.Asset) lottieCompositionSpec).m242unboximpl());
            }
            return LottieCompositionFactory.fromAsset(context, ((LottieCompositionSpec.Asset) lottieCompositionSpec).m242unboximpl(), str);
        }
        if (lottieCompositionSpec instanceof LottieCompositionSpec.JsonString) {
            if (Intrinsics.areEqual(str, DefaultCacheKey)) {
                str = String.valueOf(((LottieCompositionSpec.JsonString) lottieCompositionSpec).m263unboximpl().hashCode());
            }
            return LottieCompositionFactory.fromJsonString(((LottieCompositionSpec.JsonString) lottieCompositionSpec).m263unboximpl(), str);
        }
        if (!(lottieCompositionSpec instanceof LottieCompositionSpec.ContentProvider)) {
            throw new NoWhenBranchMatchedException();
        }
        LottieCompositionSpec.ContentProvider contentProvider = (LottieCompositionSpec.ContentProvider) lottieCompositionSpec;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(contentProvider.m249unboximpl());
        if (Intrinsics.areEqual(str, DefaultCacheKey)) {
            str = contentProvider.m249unboximpl().toString();
        }
        return LottieCompositionFactory.fromJsonInputStream(inputStreamOpenInputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object loadImagesFromAssets(Context context, LottieComposition lottieComposition, String str, Continuation<? super Unit> continuation) {
        if (!lottieComposition.hasImages()) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00692(lottieComposition, context, str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadImagesFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LottieComposition $composition;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $imageAssetsFolder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00692(LottieComposition lottieComposition, Context context, String str, Continuation<? super C00692> continuation) {
            super(2, continuation);
            this.$composition = lottieComposition;
            this.$context = context;
            this.$imageAssetsFolder = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00692(this.$composition, this.$context, this.$imageAssetsFolder, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (LottieImageAsset lottieImageAsset : this.$composition.getImages().values()) {
                Intrinsics.checkNotNullExpressionValue(lottieImageAsset, "asset");
                RememberLottieCompositionKt.maybeDecodeBase64Image(lottieImageAsset);
                RememberLottieCompositionKt.maybeLoadImageFromAsset(this.$context, lottieImageAsset, this.$imageAssetsFolder);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeLoadImageFromAsset(Context context, LottieImageAsset lottieImageAsset, String str) {
        if (lottieImageAsset.getBitmap() != null || str == null) {
            return;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open(Intrinsics.stringPlus(str, lottieImageAsset.getFileName()));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "try {\n        context.as…, e)\n        return\n    }");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                lottieImageAsset.setBitmap(Utils.resizeBitmapIfNeeded(BitmapFactoryInstrumentation.decodeStream(inputStreamOpen, (Rect) null, options), lottieImageAsset.getWidth(), lottieImageAsset.getHeight()));
            } catch (IllegalArgumentException e) {
                Logger.warning("Unable to decode image.", e);
            }
        } catch (IOException e2) {
            Logger.warning("Unable to open asset.", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeDecodeBase64Image(LottieImageAsset lottieImageAsset) {
        if (lottieImageAsset.getBitmap() != null) {
            return;
        }
        String fileName = lottieImageAsset.getFileName();
        Intrinsics.checkNotNullExpressionValue(fileName, "filename");
        if (!StringsKt.startsWith$default(fileName, "data:", false, 2, (Object) null) || StringsKt.indexOf$default(fileName, "base64,", 0, false, 6, (Object) null) <= 0) {
            return;
        }
        try {
            String strSubstring = fileName.substring(StringsKt.indexOf$default(fileName, ',', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = 160;
            lottieImageAsset.setBitmap(BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
        } catch (IllegalArgumentException e) {
            Logger.warning("data URL did not have correct base64 format.", e);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2, reason: invalid class name */
    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$loadFontsFromAssets$2", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LottieComposition $composition;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fontAssetsFolder;
        final /* synthetic */ String $fontFileExtension;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LottieComposition lottieComposition, Context context, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$composition = lottieComposition;
            this.$context = context;
            this.$fontAssetsFolder = str;
            this.$fontFileExtension = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$composition, this.$context, this.$fontAssetsFolder, this.$fontFileExtension, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (Font font : this.$composition.getFonts().values()) {
                Context context = this.$context;
                Intrinsics.checkNotNullExpressionValue(font, "font");
                RememberLottieCompositionKt.maybeLoadTypefaceFromAssets(context, font, this.$fontAssetsFolder, this.$fontFileExtension);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object loadFontsFromAssets(Context context, LottieComposition lottieComposition, String str, String str2, Continuation<? super Unit> continuation) {
        Object objWithContext;
        return (!lottieComposition.getFonts().isEmpty() && (objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(lottieComposition, context, str, str2, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeLoadTypefaceFromAssets(Context context, Font font, String str, String str2) {
        String str3 = ((Object) str) + ((Object) font.getFamily()) + str2;
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str3);
            try {
                Intrinsics.checkNotNullExpressionValue(typefaceCreateFromAsset, "typefaceWithDefaultStyle");
                String style = font.getStyle();
                Intrinsics.checkNotNullExpressionValue(style, "font.style");
                font.setTypeface(typefaceForStyle(typefaceCreateFromAsset, style));
            } catch (Exception e) {
                Logger.error("Failed to create " + ((Object) font.getFamily()) + " typeface with style=" + ((Object) font.getStyle()) + '!', e);
            }
        } catch (Exception e2) {
            Logger.error("Failed to find typeface in assets with path " + str3 + '.', e2);
        }
    }

    private static final Typeface typefaceForStyle(Typeface typeface, String str) {
        String str2 = str;
        int i = 0;
        boolean zContains$default = StringsKt.contains$default(str2, "Italic", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(str2, "Bold", false, 2, (Object) null);
        if (zContains$default && zContains$default2) {
            i = 3;
        } else if (zContains$default) {
            i = 2;
        } else if (zContains$default2) {
            i = 1;
        }
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureTrailingSlash(String str) {
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        return StringsKt.endsWith$default(str2, '/', false, 2, (Object) null) ? str : Intrinsics.stringPlus(str, "/");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureLeadingPeriod(String str) {
        return (StringsKt.isBlank(str) || StringsKt.startsWith$default(str, ".", false, 2, (Object) null)) ? str : Intrinsics.stringPlus(".", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object await(LottieTask<T> lottieTask, Continuation<? super T> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        lottieTask.addListener(new LottieListener() { // from class: com.airbnb.lottie.compose.RememberLottieCompositionKt$await$2$1
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(T t) {
                if (cancellableContinuation.isCompleted()) {
                    return;
                }
                Continuation continuation2 = cancellableContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(t));
            }
        }).addFailureListener(new LottieListener() { // from class: com.airbnb.lottie.compose.RememberLottieCompositionKt$await$2$2
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Throwable th) {
                if (cancellableContinuation.isCompleted()) {
                    return;
                }
                Continuation continuation2 = cancellableContinuation;
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNullExpressionValue(th, "e");
                continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(th)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$1", f = "rememberLottieComposition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00701 extends SuspendLambda implements Function3<Integer, Throwable, Continuation<? super Boolean>, Object> {
        int label;

        C00701(Continuation<? super C00701> continuation) {
            super(3, continuation);
        }

        public final Object invoke(int i, Throwable th, Continuation<? super Boolean> continuation) {
            return new C00701(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Number) obj).intValue(), (Throwable) obj2, (Continuation<? super Boolean>) obj3);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3, reason: invalid class name */
    /* JADX INFO: compiled from: rememberLottieComposition.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", i = {0, 0, 1, 1}, l = {Constants.INACTIVITY_DELAY_SECOND, 92}, m = "invokeSuspend", n = {"exception", "failedCount", "exception", "failedCount"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cacheKey;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fontAssetsFolder;
        final /* synthetic */ String $fontFileExtension;
        final /* synthetic */ String $imageAssetsFolder;
        final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> $onRetry;
        final /* synthetic */ MutableState<LottieCompositionResultImpl> $result$delegate;
        final /* synthetic */ LottieCompositionSpec $spec;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, LottieCompositionSpec lottieCompositionSpec, String str, String str2, String str3, String str4, MutableState<LottieCompositionResultImpl> mutableState, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onRetry = function3;
            this.$context = context;
            this.$spec = lottieCompositionSpec;
            this.$imageAssetsFolder = str;
            this.$fontAssetsFolder = str2;
            this.$fontFileExtension = str3;
            this.$cacheKey = str4;
            this.$result$delegate = mutableState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onRetry, this.$context, this.$spec, this.$imageAssetsFolder, this.$fontAssetsFolder, this.$fontFileExtension, this.$cacheKey, this.$result$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:18:0x0046  */
        /* JADX WARN: Code duplicated, block: B:23:0x0064 A[PHI: r0 r4
  0x0064: PHI (r0v4 int) = (r0v6 int), (r0v7 int) binds: [B:22:0x0062, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r4v4 java.lang.Throwable) = (r4v6 java.lang.Throwable), (r4v7 java.lang.Throwable) binds: [B:22:0x0062, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x00ad A[ADDED_TO_REGION] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
        
            if (r14 == r1) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            if (((java.lang.Boolean) r14).booleanValue() != false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
        
            if (r14 == r1) goto L26;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008c -> B:27:0x008f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            Throwable th;
            int i2;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                i = 0;
                th = null;
                if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isSuccess()) {
                    if (i != 0) {
                        Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function3 = this.$onRetry;
                        Integer numBoxInt = Boxing.boxInt(i);
                        Intrinsics.checkNotNull(th);
                        this.L$0 = th;
                        this.I$0 = i;
                        this.label = 1;
                        obj = function3.invoke(numBoxInt, th, this);
                    } else {
                        Throwable th3 = th;
                        i2 = i;
                        th2 = th3;
                        this.L$0 = th2;
                        this.I$0 = i2;
                        this.label = 2;
                        obj = RememberLottieCompositionKt.lottieComposition(this.$context, this.$spec, RememberLottieCompositionKt.ensureTrailingSlash(this.$imageAssetsFolder), RememberLottieCompositionKt.ensureTrailingSlash(this.$fontAssetsFolder), RememberLottieCompositionKt.ensureLeadingPeriod(this.$fontFileExtension), this.$cacheKey, (Continuation) this);
                    }
                    return coroutine_suspended;
                }
                if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isComplete() && th != null) {
                    RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).completeExceptionally$lottie_compose_release(th);
                }
                return Unit.INSTANCE;
            }
            if (i3 == 1) {
                i = this.I$0;
                th = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i3 == 2) {
                i2 = this.I$0;
                th2 = (Throwable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th4) {
                    int i4 = i2;
                    th = th4;
                    i = i4 + 1;
                    if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isSuccess()) {
                        if (i != 0) {
                            Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function4 = this.$onRetry;
                            Integer numBoxInt2 = Boxing.boxInt(i);
                            Intrinsics.checkNotNull(th);
                            this.L$0 = th;
                            this.I$0 = i;
                            this.label = 1;
                            obj = function4.invoke(numBoxInt2, th, this);
                        } else {
                            Throwable th5 = th;
                            i2 = i;
                            th2 = th5;
                            this.L$0 = th2;
                            this.I$0 = i2;
                            this.label = 2;
                            obj = RememberLottieCompositionKt.lottieComposition(this.$context, this.$spec, RememberLottieCompositionKt.ensureTrailingSlash(this.$imageAssetsFolder), RememberLottieCompositionKt.ensureTrailingSlash(this.$fontAssetsFolder), RememberLottieCompositionKt.ensureLeadingPeriod(this.$fontFileExtension), this.$cacheKey, (Continuation) this);
                        }
                        return coroutine_suspended;
                    }
                    if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isComplete()) {
                        RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).completeExceptionally$lottie_compose_release(th);
                    }
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).complete$lottie_compose_release((LottieComposition) obj);
            int i5 = i2;
            th = th2;
            i = i5;
            if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isSuccess()) {
                if (i != 0) {
                    Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function5 = this.$onRetry;
                    Integer numBoxInt3 = Boxing.boxInt(i);
                    Intrinsics.checkNotNull(th);
                    this.L$0 = th;
                    this.I$0 = i;
                    this.label = 1;
                    obj = function5.invoke(numBoxInt3, th, this);
                } else {
                    Throwable th6 = th;
                    i2 = i;
                    th2 = th6;
                    this.L$0 = th2;
                    this.I$0 = i2;
                    this.label = 2;
                    obj = RememberLottieCompositionKt.lottieComposition(this.$context, this.$spec, RememberLottieCompositionKt.ensureTrailingSlash(this.$imageAssetsFolder), RememberLottieCompositionKt.ensureTrailingSlash(this.$fontAssetsFolder), RememberLottieCompositionKt.ensureLeadingPeriod(this.$fontFileExtension), this.$cacheKey, (Continuation) this);
                }
                return coroutine_suspended;
            }
            if (!RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).isComplete()) {
                RememberLottieCompositionKt.m281rememberLottieComposition$lambda1(this.$result$delegate).completeExceptionally$lottie_compose_release(th);
            }
            return Unit.INSTANCE;
        }
    }
}
