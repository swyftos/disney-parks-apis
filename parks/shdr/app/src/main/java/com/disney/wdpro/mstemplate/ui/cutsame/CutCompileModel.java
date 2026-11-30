package com.disney.wdpro.mstemplate.ui.cutsame;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.mapapi.search.route.v2.drive.DriveRouteConstant;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.mstemplate.base.BaseViewModel;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.engine.util.PathUtils;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.manager.TemplateClipListStore;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.mstemplate.utils.StorageExt;
import com.disney.wdpro.mstemplate.utils.TemplateAnalyticsUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\rH\u0002J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000eH\u0007J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0002J\u0018\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0007H\u0002J \u0010&\u001a\u00020\t*\u00020$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0(H\u0002J4\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u000e2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0-H\u0002JB\u0010/\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u000e2\u0006\u00100\u001a\u0002012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0-H\u0083@¢\u0006\u0002\u00102R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f0\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012¨\u00064"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileModel;", "Lcom/disney/wdpro/mstemplate/base/BaseViewModel;", "<init>", "()V", "frameExtractionJob", "Lkotlinx/coroutines/Job;", "frameExtractionStopped", "", "cancelFrameExtraction", "", "_frameResult", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Result;", "", "", "frameResult", "Lkotlinx/coroutines/flow/StateFlow;", "getFrameResult", "()Lkotlinx/coroutines/flow/StateFlow;", "_compileStatus", "Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileModel$CompileStatus;", "compileStatus", "getCompileStatus", "updateCompileStatus", "status", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getTemplateClipList", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "saveCompileVideoFrameIntervalSecPhoto", "mTemplateId", "cutImageInputSrcPath", "srcPath", "destPath", "cutImageInputBitmap", "originalBitmap", "Landroid/graphics/Bitmap;", "checkAvailableSpace", "use", "block", "Lkotlin/Function1;", "processGifFrameExtraction", "clip", "templateId", "savedPathList", "", "errorFrameList", "processVideoFrameExtraction", "intervalSec", "", "(Lcom/disney/wdpro/mstemplate/bean/TemplateClip;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CompileStatus", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CutCompileModel extends BaseViewModel {
    private Job frameExtractionJob;
    private boolean frameExtractionStopped;
    private final MutableStateFlow _frameResult = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow _compileStatus = StateFlowKt.MutableStateFlow(CompileStatus.IDLE);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/cutsame/CutCompileModel$CompileStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "RUNNING", DriveRouteConstant.ErrorMsg.SUCCESS, "FAILED", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum CompileStatus {
        IDLE,
        RUNNING,
        SUCCESS,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel$processVideoFrameExtraction$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel", f = "CutCompileModel.kt", l = {406}, m = "processVideoFrameExtraction")
    static final class C03811 extends ContinuationImpl {
        float F$0;
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C03811(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CutCompileModel.this.processVideoFrameExtraction(null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel$saveCompileVideoFrameIntervalSecPhoto$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel$saveCompileVideoFrameIntervalSecPhoto$1", f = "CutCompileModel.kt", l = {116, 180}, m = "invokeSuspend")
    static final class C03821 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mTemplateId;
        float F$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03821(String str, Continuation continuation) {
            super(2, continuation);
            this.$mTemplateId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C03821 c03821 = CutCompileModel.this.new C03821(this.$mTemplateId, continuation);
            c03821.L$0 = obj;
            return c03821;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0277 A[Catch: CancellationException -> 0x006b, Exception -> 0x0228, TryCatch #5 {CancellationException -> 0x006b, blocks: (B:14:0x0062, B:59:0x01cd, B:46:0x0162, B:48:0x016f, B:51:0x0177, B:53:0x0195, B:55:0x01ba, B:94:0x024a, B:96:0x025e, B:99:0x0265, B:101:0x026e, B:100:0x026a, B:102:0x0277, B:103:0x0287, B:83:0x0205, B:86:0x0213), top: B:159:0x0062, outer: #14 }] */
        /* JADX WARN: Code duplicated, block: B:168:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x015c A[Catch: Exception -> 0x0030, CancellationException -> 0x03ed, TRY_LEAVE, TryCatch #14 {CancellationException -> 0x03ed, Exception -> 0x0030, blocks: (B:7:0x0029, B:123:0x02fd, B:125:0x0303, B:127:0x0316, B:130:0x031f, B:135:0x0359, B:136:0x035d, B:138:0x0370, B:139:0x039f, B:43:0x0154, B:45:0x015c, B:110:0x02a4, B:115:0x02c6, B:116:0x02d3, B:118:0x02d9, B:120:0x02e7, B:121:0x02eb, B:140:0x03b1, B:109:0x02a3, B:104:0x0288, B:107:0x028f, B:19:0x0075, B:21:0x0081, B:23:0x00a3, B:25:0x00ab, B:27:0x00da, B:28:0x00fe, B:30:0x0104, B:32:0x0111, B:33:0x0115, B:34:0x0123, B:36:0x0129, B:39:0x0139, B:41:0x013f, B:42:0x0143, B:14:0x0062, B:59:0x01cd, B:46:0x0162, B:48:0x016f, B:51:0x0177, B:53:0x0195, B:55:0x01ba, B:94:0x024a, B:96:0x025e, B:99:0x0265, B:101:0x026e, B:100:0x026a, B:102:0x0277, B:103:0x0287, B:83:0x0205, B:86:0x0213), top: B:172:0x000d, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x016f A[Catch: CancellationException -> 0x006b, Exception -> 0x0235, TRY_LEAVE, TryCatch #2 {Exception -> 0x0235, blocks: (B:46:0x0162, B:48:0x016f, B:53:0x0195), top: B:153:0x0162 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0175  */
        /* JADX WARN: Code duplicated, block: B:58:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:66:0x01e2 A[Catch: all -> 0x01ec, TryCatch #3 {all -> 0x01ec, blocks: (B:64:0x01dc, B:66:0x01e2, B:68:0x01e8, B:71:0x01ef, B:72:0x01f2), top: B:155:0x01dc }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01e8 A[Catch: all -> 0x01ec, TryCatch #3 {all -> 0x01ec, blocks: (B:64:0x01dc, B:66:0x01e2, B:68:0x01e8, B:71:0x01ef, B:72:0x01f2), top: B:155:0x01dc }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01ef A[Catch: all -> 0x01ec, TryCatch #3 {all -> 0x01ec, blocks: (B:64:0x01dc, B:66:0x01e2, B:68:0x01e8, B:71:0x01ef, B:72:0x01f2), top: B:155:0x01dc }] */
        /* JADX WARN: Code duplicated, block: B:86:0x0213 A[Catch: CancellationException -> 0x006b, Exception -> 0x020d, TRY_LEAVE, TryCatch #1 {Exception -> 0x020d, blocks: (B:83:0x0205, B:86:0x0213), top: B:151:0x0205 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x0344 -> B:134:0x0350). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01c2 -> B:166:0x01cd). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 1007
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel.C03821.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkAvailableSpace() {
        return StorageExt.INSTANCE.hasEnoughSpace(1073741824L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cutImageInputBitmap(String destPath, Bitmap originalBitmap) {
        Pair pair;
        float compileDefaultImageMaxWidthHeightKey = AppConfigManager.INSTANCE.getCompileDefaultImageMaxWidthHeightKey();
        int width = originalBitmap.getWidth();
        int height = originalBitmap.getHeight();
        float fMax = Math.max(width, height);
        if (fMax > compileDefaultImageMaxWidthHeightKey) {
            float f = compileDefaultImageMaxWidthHeightKey / fMax;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(originalBitmap, RangesKt.coerceAtLeast(MathKt.roundToInt(width * f), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(height * f), 1), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(this, width, height, filter)");
            pair = new Pair(bitmapCreateScaledBitmap, Boolean.TRUE);
        } else {
            pair = new Pair(originalBitmap, Boolean.FALSE);
        }
        Bitmap bitmap = (Bitmap) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(destPath);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                if (zBooleanValue) {
                    originalBitmap.recycle();
                }
                if (!Intrinsics.areEqual(bitmap, originalBitmap)) {
                    bitmap.recycle();
                }
                return destPath;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (zBooleanValue) {
                originalBitmap.recycle();
            }
            if (!Intrinsics.areEqual(bitmap, originalBitmap)) {
                bitmap.recycle();
            }
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cutImageInputSrcPath(String srcPath, String destPath) throws IOException {
        Bitmap bitmapCreateScaledBitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(srcPath, options);
        Pair pair = TuplesKt.to(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        if (iIntValue > 0 && iIntValue2 > 0) {
            float fCoerceAtLeast = 720 / RangesKt.coerceAtLeast(Math.max(iIntValue, iIntValue2), 1);
            options.inSampleSize = RangesKt.coerceAtLeast((int) (1 / fCoerceAtLeast), 1);
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(srcPath, options);
            Intrinsics.checkNotNull(bitmapDecodeFile);
            if (fCoerceAtLeast < 1.0f) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, RangesKt.coerceAtLeast(MathKt.roundToInt(iIntValue * fCoerceAtLeast), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(iIntValue2 * fCoerceAtLeast), 1), true);
                if (!Intrinsics.areEqual(bitmapCreateScaledBitmap, bitmapDecodeFile)) {
                    bitmapDecodeFile.recycle();
                }
            } else {
                bitmapCreateScaledBitmap = bitmapDecodeFile;
            }
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 30;
            int i2 = 80;
            int i3 = 30;
            while (i <= i2) {
                int i4 = (i + i2) >>> 1;
                byteArrayOutputStream.reset();
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                if (byteArrayOutputStream.size() <= 51200) {
                    i = i4 + 1;
                    i3 = i4;
                } else {
                    i2 = i4 - 1;
                }
            }
            Bitmap bitmap = bitmapCreateScaledBitmap;
            while (byteArrayOutputStream.size() > 51200) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getWidth() * 0.85f), 240), RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getHeight() * 0.85f), 240), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
                if (!Intrinsics.areEqual(bitmap, bitmapCreateScaledBitmap) && !Intrinsics.areEqual(bitmap, bitmapCreateScaledBitmap2)) {
                    bitmap.recycle();
                }
                byteArrayOutputStream.reset();
                bitmapCreateScaledBitmap2.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                bitmap = bitmapCreateScaledBitmap2;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(destPath);
            try {
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                if (!Intrinsics.areEqual(bitmap, bitmapCreateScaledBitmap)) {
                    bitmap.recycle();
                }
                if (!Intrinsics.areEqual(bitmapCreateScaledBitmap, bitmapDecodeFile)) {
                    bitmapCreateScaledBitmap.recycle();
                    return destPath;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
        return destPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TemplateClip> getTemplateClipList() {
        return TemplateClipListStore.INSTANCE.getAll();
    }

    private final void processGifFrameExtraction(TemplateClip clip, String templateId, final List<String> savedPathList, final List<String> errorFrameList) {
        try {
            String filePath = clip.getFilePath();
            Intrinsics.checkNotNull(filePath);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(clip.getInPoint(), 0L);
            try {
                final String compileVideoFrameIntervalSecPath = PathUtils.INSTANCE.getCompileVideoFrameIntervalSecPath(templateId, jCoerceAtLeast);
                Glide.with(VideoTemplateContext.INSTANCE.getInstance().getContext()).asBitmap().load(filePath).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel.processGifFrameExtraction.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(Drawable errorDrawable) {
                        errorFrameList.add(compileVideoFrameIntervalSecPath);
                    }

                    public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        try {
                            if (StringsKt.isBlank(CutCompileModel.this.cutImageInputBitmap(compileVideoFrameIntervalSecPath, resource))) {
                                errorFrameList.add(compileVideoFrameIntervalSecPath);
                            } else {
                                savedPathList.add(compileVideoFrameIntervalSecPath);
                            }
                        } catch (Exception unused) {
                            errorFrameList.add(compileVideoFrameIntervalSecPath);
                        }
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }
                });
            } catch (Exception unused) {
                errorFrameList.add(filePath + BridgeUtil.UNDERLINE_STR + jCoerceAtLeast);
            }
        } catch (Exception unused2) {
            String filePath2 = clip.getFilePath();
            if (filePath2 == null) {
                filePath2 = "unknown_gif";
            }
            errorFrameList.add(filePath2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd A[Catch: Exception -> 0x01b8, CancellationException -> 0x01c7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01b8, blocks: (B:75:0x01a5, B:24:0x00bd, B:74:0x0198, B:76:0x01b3), top: B:92:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x010c  */
    /* JADX WARN: Code duplicated, block: B:36:0x011d  */
    /* JADX WARN: Code duplicated, block: B:40:0x012d A[Catch: all -> 0x0131, TryCatch #6 {all -> 0x0131, blocks: (B:38:0x0124, B:40:0x012d, B:43:0x0136), top: B:97:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0136 A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #6 {all -> 0x0131, blocks: (B:38:0x0124, B:40:0x012d, B:43:0x0136), top: B:97:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0143 A[Catch: Exception -> 0x0147, CancellationException -> 0x0154, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0154, blocks: (B:34:0x0118, B:46:0x013d, B:48:0x0143, B:61:0x0164, B:63:0x016a, B:64:0x016d, B:65:0x016e), top: B:95:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x016e A[Catch: Exception -> 0x0147, CancellationException -> 0x0154, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0154, blocks: (B:34:0x0118, B:46:0x013d, B:48:0x0143, B:61:0x0164, B:63:0x016a, B:64:0x016d, B:65:0x016e), top: B:95:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3, types: [com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel$processVideoFrameExtraction$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r17v3, types: [com.disney.wdpro.mstemplate.engine.EditorEngine] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel$processVideoFrameExtraction$1] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.disney.wdpro.mstemplate.bean.TemplateClip] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x010c -> B:95:0x0118). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0198 -> B:75:0x01a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object processVideoFrameExtraction(com.disney.wdpro.mstemplate.bean.TemplateClip r25, java.lang.String r26, long r27, java.util.List<java.lang.String> r29, java.util.List<java.lang.String> r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.mstemplate.ui.cutsame.CutCompileModel.processVideoFrameExtraction(com.disney.wdpro.mstemplate.bean.TemplateClip, java.lang.String, long, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void use(Bitmap bitmap, Function1 function1) {
        try {
            function1.invoke(bitmap);
        } finally {
            bitmap.recycle();
        }
    }

    public final void cancelFrameExtraction() {
        this.frameExtractionStopped = true;
        Job job = this.frameExtractionJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
    }

    public final StateFlow getCompileStatus() {
        return this._compileStatus;
    }

    public final StateFlow getFrameResult() {
        return this._frameResult;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void saveCompileVideoFrameIntervalSecPhoto(String mTemplateId) {
        Intrinsics.checkNotNullParameter(mTemplateId, "mTemplateId");
        if (this.frameExtractionStopped) {
            return;
        }
        Job job = this.frameExtractionJob;
        if (job == null || !job.isActive()) {
            if (!StringsKt.isBlank(mTemplateId)) {
                this.frameExtractionJob = launchIO(new C03821(mTemplateId, null));
                return;
            }
            MutableStateFlow mutableStateFlow = this._frameResult;
            Result.Companion companion = Result.Companion;
            mutableStateFlow.setValue(Result.m3345boximpl(Result.m3346constructorimpl(ResultKt.createFailure(new Exception("Invalid templateId")))));
        }
    }

    public final void updateCompileStatus(CompileStatus status, AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        if (status == CompileStatus.FAILED) {
            TemplateAnalyticsUtils templateAnalyticsUtils = TemplateAnalyticsUtils.INSTANCE;
            templateAnalyticsUtils.trackWithPageView(analyticsHelper, templateAnalyticsUtils.createTemplateExportingMap("export_failed", Constant.INSTANCE.getTemplateName()));
        }
        this._compileStatus.setValue(status);
    }
}
