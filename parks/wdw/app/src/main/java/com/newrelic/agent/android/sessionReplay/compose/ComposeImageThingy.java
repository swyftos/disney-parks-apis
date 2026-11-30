package com.newrelic.agent.android.sessionReplay.compose;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.LruCache;
import androidx.compose.ui.e;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.ImageCompressionUtils;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.internal.ComposePainterReflectionUtils;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import g3.v;
import h2.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l2.d;
import m2.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import x2.h;
import x2.h0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 i2\u00020\u0001:\u0001iB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010!\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010\u0017J\u0019\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u00101\u001a\u0002002\n\u0010/\u001a\u00060-j\u0002`.H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u000103H\u0016¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u0002002\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000103H\u0016¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020*H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010\u000fJ\u000f\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010\u000fJ\u000f\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010\u000fJ\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010E\u001a\n\u0012\u0004\u0012\u00020D\u0018\u0001032\u0006\u0010C\u001a\u00020\u0001H\u0016¢\u0006\u0004\bE\u0010FJ\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020I032\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020GH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020GH\u0016¢\u0006\u0004\bN\u0010MJ\u0019\u0010O\u001a\u00020*2\b\u0010C\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0018\u0010S\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010UR\"\u0010;\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010V\u001a\u0004\bW\u0010<\"\u0004\bX\u0010YR\u0014\u0010Z\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\\\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010TR\u001a\u0010^\u001a\u00020]8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001d\u0010e\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010\u000fR\u001b\u0010h\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010c\u001a\u0004\bg\u0010\u000f¨\u0006j"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Lg3/v;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Lg3/v;Lcom/newrelic/agent/android/AgentConfiguration;)V", "Lx2/h;", "extractContentScale", "()Lx2/h;", "", "extractImageFromModifierInfo", "()Ljava/lang/String;", "", "modifier", "Ll2/d;", "extractPainterFromModifier", "(Ljava/lang/Object;)Ll2/d;", "painter", "convertPainterToBase64", "(Ll2/d;)Ljava/lang/String;", "Ll2/a;", "bitmapPainter", "Landroid/graphics/Bitmap;", "extractBitmapFromBitmapPainter", "(Ll2/a;)Landroid/graphics/Bitmap;", "Lm2/q;", "vectorPainter", "createBitmapFromVectorPainter", "(Lm2/q;)Landroid/graphics/Bitmap;", "asyncImagePainter", "extractBitmapFromAsyncImagePainter", "(Ll2/d;)Landroid/graphics/Bitmap;", "createBitmapFromPainter", "generateCacheKey", "bitmap", "bitmapToBase64", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "node", "", "shouldUnMaskImage", "(Lg3/v;)Z", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cssBuilder", "", "generateImageCss", "(Ljava/lang/StringBuilder;)V", "", "getSubviews", "()Ljava/util/List;", "subviews", "setSubviews", "(Ljava/util/List;)V", "getViewDetails", "()Ljava/lang/Object;", "shouldRecordSubviews", "()Z", "getCssSelector", "generateCssDescription", "generateInlineCss", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "getViewId", "()I", "getParentViewId", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Z", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "Lg3/v;", "imageData", "Ljava/lang/String;", "Ljava/util/List;", "Z", "getShouldRecordSubviews", "setShouldRecordSubviews", "(Z)V", "contentScale", "Lx2/h;", "backgroundColor", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "imageDataUrl$delegate", "Lkotlin/Lazy;", "getImageDataUrl", "imageDataUrl", "backgroundSize$delegate", "getBackgroundSize", "backgroundSize", "Companion", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public class ComposeImageThingy implements SessionReplayViewThingyInterface {

    @NotNull
    private static final String LOG_TAG = "ComposeImageThingy";
    private static final int MAX_CACHE_SIZE_BYTES = 52428800;

    @NotNull
    private final String backgroundColor;

    /* JADX INFO: renamed from: backgroundSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy backgroundSize;

    @NotNull
    private final h contentScale;

    @Nullable
    private volatile String imageData;

    /* JADX INFO: renamed from: imageDataUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imageDataUrl;

    @NotNull
    private final v semanticsNode;

    @NotNull
    private final SessionReplayConfiguration sessionReplayConfiguration;
    private boolean shouldRecordSubviews;

    @NotNull
    private List<? extends SessionReplayViewThingyInterface> subviews;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ExecutorService imageExtractionExecutor = Executors.newCachedThreadPool();

    @NotNull
    private static final ComposeImageThingy$Companion$imageCache$1 imageCache = new LruCache<String, String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$Companion$imageCache$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return value.length() * 2;
        }
    };

    @Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion;", "", "()V", "LOG_TAG", "", "MAX_CACHE_SIZE_BYTES", "", "imageCache", "com/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion$imageCache$1", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion$imageCache$1;", "imageExtractionExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "clearImageCache", "", "getCacheStats", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clearImageCache() {
            ComposeImageThingy.imageCache.evictAll();
        }

        @NotNull
        public final String getCacheStats() {
            return "Cache stats - Size: " + ComposeImageThingy.imageCache.size() + ", Hits: " + ComposeImageThingy.imageCache.hitCount() + ", Misses: " + ComposeImageThingy.imageCache.missCount();
        }

        private Companion() {
        }
    }

    public ComposeImageThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull v vVar, @NotNull AgentConfiguration agentConfiguration) {
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(vVar, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        this.semanticsNode = vVar;
        this.subviews = CollectionsKt.emptyList();
        String str = composeViewDetails.backgroundColor;
        this.backgroundColor = str == null ? "transparent" : str;
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        Intrinsics.checkNotNullExpressionValue(sessionReplayConfiguration, "agentConfiguration.sessionReplayConfiguration");
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        this.contentScale = extractContentScale();
        if (shouldUnMaskImage(vVar)) {
            imageExtractionExecutor.execute(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.compose.a
                @Override // java.lang.Runnable
                public final void run() {
                    ComposeImageThingy.m181_init_$lambda0(this.a);
                }
            });
        }
        this.imageDataUrl = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$imageDataUrl$2
            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                String str2 = this.this$0.imageData;
                if (str2 != null) {
                    return ImageCompressionUtils.toImageDataUrl(str2);
                }
                return null;
            }
        });
        this.backgroundSize = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$backgroundSize$2
            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                h hVar = this.this$0.contentScale;
                h.a aVar = h.a;
                if (Intrinsics.areEqual(hVar, aVar.b())) {
                    return ComposeSessionReplayConstants.CSS.FULL_SIZE;
                }
                if (Intrinsics.areEqual(hVar, aVar.a())) {
                    return ComposeSessionReplayConstants.CSS.COVER;
                }
                if (Intrinsics.areEqual(hVar, aVar.e()) ? true : Intrinsics.areEqual(hVar, aVar.f())) {
                    return ComposeSessionReplayConstants.CSS.CONTAIN;
                }
                if (Intrinsics.areEqual(hVar, aVar.d())) {
                    return ComposeSessionReplayConstants.CSS.FULL_WIDTH_AUTO_HEIGHT;
                }
                return Intrinsics.areEqual(hVar, aVar.c()) ? ComposeSessionReplayConstants.CSS.AUTO_WIDTH_FULL_HEIGHT : ComposeSessionReplayConstants.CSS.AUTO;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m181_init_$lambda0(ComposeImageThingy composeImageThingy) {
        Intrinsics.checkNotNullParameter(composeImageThingy, "this$0");
        try {
            composeImageThingy.imageData = composeImageThingy.extractImageFromModifierInfo();
        } catch (Exception unused) {
        }
    }

    private final String bitmapToBase64(Bitmap bitmap) {
        return ImageCompressionUtils.bitmapToBase64(bitmap);
    }

    private final String convertPainterToBase64(d painter) {
        Bitmap bitmapExtractBitmapFromAsyncImagePainter;
        try {
            String strGenerateCacheKey = generateCacheKey(painter);
            ComposeImageThingy$Companion$imageCache$1 composeImageThingy$Companion$imageCache$1 = imageCache;
            String str = composeImageThingy$Companion$imageCache$1.get(strGenerateCacheKey);
            if (str != null) {
                return str;
            }
            if (painter instanceof l2.a) {
                bitmapExtractBitmapFromAsyncImagePainter = extractBitmapFromBitmapPainter((l2.a) painter);
            } else if (painter instanceof q) {
                bitmapExtractBitmapFromAsyncImagePainter = createBitmapFromVectorPainter((q) painter);
            } else {
                String simpleName = painter.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "painter.javaClass.simpleName");
                bitmapExtractBitmapFromAsyncImagePainter = StringsKt.contains$default((CharSequence) simpleName, (CharSequence) ComposeSessionReplayConstants.PainterClassNames.ASYNC_IMAGE_PAINTER, false, 2, (Object) null) ? extractBitmapFromAsyncImagePainter(painter) : createBitmapFromPainter(painter);
            }
            if (bitmapExtractBitmapFromAsyncImagePainter != null && !bitmapExtractBitmapFromAsyncImagePainter.isRecycled()) {
                String strBitmapToBase64 = bitmapToBase64(bitmapExtractBitmapFromAsyncImagePainter);
                if (strBitmapToBase64 != null) {
                    composeImageThingy$Companion$imageCache$1.put(strGenerateCacheKey, strBitmapToBase64);
                }
                return strBitmapToBase64;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final Bitmap createBitmapFromPainter(d painter) {
        try {
            long jK = painter.k();
            float fK = k.k(jK);
            int iWidth = (Float.isInfinite(fK) || Float.isNaN(fK)) ? this.viewDetails.frame.width() : (int) k.k(jK);
            float fI = k.i(jK);
            int iHeight = (Float.isInfinite(fI) || Float.isNaN(fI)) ? this.viewDetails.frame.height() : (int) k.i(jK);
            if (iWidth > 0 && iHeight > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
                Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
                new Canvas(bitmapCreateBitmap).drawColor(0, PorterDuff.Mode.MULTIPLY);
                return bitmapCreateBitmap;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final Bitmap createBitmapFromVectorPainter(q vectorPainter) {
        int iIntValue;
        Bitmap bitmapExtractCachedBitmapFromVectorPainter;
        try {
            long jK = vectorPainter.k();
            float fK = k.k(jK);
            int iIntValue2 = 24;
            if (Float.isInfinite(fK) || Float.isNaN(fK)) {
                Integer numValueOf = Integer.valueOf(this.viewDetails.frame.width());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : 24;
            } else {
                iIntValue = (int) k.k(jK);
            }
            float fI = k.i(jK);
            if (Float.isInfinite(fI) || Float.isNaN(fI)) {
                Integer numValueOf2 = Integer.valueOf(this.viewDetails.frame.height());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
            } else {
                iIntValue2 = (int) k.i(jK);
            }
            if (iIntValue <= 0 || iIntValue2 <= 0 || (bitmapExtractCachedBitmapFromVectorPainter = ComposePainterReflectionUtils.INSTANCE.extractCachedBitmapFromVectorPainter(vectorPainter)) == null) {
                return null;
            }
            return bitmapExtractCachedBitmapFromVectorPainter;
        } catch (Exception unused) {
        }
    }

    private final Bitmap extractBitmapFromAsyncImagePainter(d asyncImagePainter) {
        try {
            ComposePainterReflectionUtils composePainterReflectionUtils = ComposePainterReflectionUtils.INSTANCE;
            Bitmap bitmapExtractBitmapFromAsyncImagePath = composePainterReflectionUtils.extractBitmapFromAsyncImagePath(asyncImagePainter);
            if (bitmapExtractBitmapFromAsyncImagePath != null) {
                return bitmapExtractBitmapFromAsyncImagePath;
            }
            d delegatePainter = composePainterReflectionUtils.getDelegatePainter(asyncImagePainter);
            if (delegatePainter != null) {
                if (delegatePainter instanceof l2.a) {
                    return extractBitmapFromBitmapPainter((l2.a) delegatePainter);
                }
                if (delegatePainter instanceof q) {
                    return createBitmapFromVectorPainter((q) delegatePainter);
                }
            }
            return null;
        } catch (Exception unused) {
        }
    }

    private final Bitmap extractBitmapFromBitmapPainter(l2.a bitmapPainter) {
        return ComposePainterReflectionUtils.INSTANCE.extractBitmapFromBitmapPainter(bitmapPainter);
    }

    private final h extractContentScale() {
        return h.a.e();
    }

    private final String extractImageFromModifierInfo() {
        try {
            Iterator it = this.semanticsNode.r().x().iterator();
            while (it.hasNext()) {
                e eVarB = ((h0) it.next()).b();
                String simpleName = eVarB.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "modifierClassName");
                if (!StringsKt.contains$default((CharSequence) simpleName, (CharSequence) ComposeSessionReplayConstants.PainterClassNames.PAINTER, false, 2, (Object) null)) {
                    String name = eVarB.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "modifier.javaClass.name");
                    if (!StringsKt.contains$default((CharSequence) name, (CharSequence) ComposeSessionReplayConstants.PainterClassNames.FOUNDATION_IMAGE, false, 2, (Object) null)) {
                        String name2 = eVarB.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "modifier.javaClass.name");
                        if (!StringsKt.contains$default((CharSequence) name2, (CharSequence) ComposeSessionReplayConstants.PainterClassNames.PAINTER_MODIFIER, false, 2, (Object) null)) {
                            continue;
                        }
                    }
                }
                d dVarExtractPainterFromModifier = extractPainterFromModifier(eVarB);
                if (dVarExtractPainterFromModifier != null) {
                    return convertPainterToBase64(dVarExtractPainterFromModifier);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final d extractPainterFromModifier(Object modifier) {
        return ComposePainterReflectionUtils.INSTANCE.extractPainterFromModifier(modifier);
    }

    private final String generateCacheKey(d painter) {
        long jK = painter.k();
        StringBuilder sb = new StringBuilder();
        sb.append(painter.getClass().getSimpleName());
        sb.append('_');
        sb.append(painter.hashCode());
        if (jK != k.b.a()) {
            float fK = k.k(jK);
            if (!Float.isInfinite(fK) && !Float.isNaN(fK)) {
                float fI = k.i(jK);
                if (!Float.isInfinite(fI) && !Float.isNaN(fI)) {
                    sb.append('_');
                    sb.append((int) k.k(jK));
                    sb.append('x');
                    sb.append((int) k.i(jK));
                }
            }
        }
        sb.append('_');
        sb.append(this.contentScale.getClass().getSimpleName());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private final void generateImageCss(StringBuilder cssBuilder) {
        if (this.imageData == null) {
            cssBuilder.append("background-color: #CCCCCC; ");
            return;
        }
        if (this.backgroundColor.length() > 0 && !Intrinsics.areEqual(this.backgroundColor, "transparent")) {
            cssBuilder.append("background-color: ");
            cssBuilder.append(this.backgroundColor);
            cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        }
        cssBuilder.append("background-image: url(");
        cssBuilder.append(getImageDataUrl());
        cssBuilder.append("); ");
        cssBuilder.append("background-size: ");
        cssBuilder.append(getBackgroundSize());
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("background-repeat: no-repeat; ");
        cssBuilder.append("background-position: center; ");
    }

    private final String getBackgroundSize() {
        return (String) this.backgroundSize.getValue();
    }

    private final String getImageDataUrl() {
        return (String) this.imageDataUrl.getValue();
    }

    private final boolean shouldUnMaskImage(v node) {
        String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
        if (ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode())) {
            return (ComposeSessionReplayConstants.PrivacyTags.MASK.equals(effectivePrivacyTag) || this.sessionReplayConfiguration.isMaskAllImages()) ? false : true;
        }
        return true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        Map<String, String> map = rRWebElementNodeGenerateRRWebNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map, "node.attributes.metadata");
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(parentId, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateImageCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @Nullable
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        String imageDataUrl;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof ComposeImageThingy)) {
            return CollectionsKt.emptyList();
        }
        HashMap map = new HashMap(8);
        ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
        ComposeViewDetails composeViewDetails = composeImageThingy.viewDetails;
        if (!Intrinsics.areEqual(this.viewDetails.frame, composeViewDetails.frame)) {
            map.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Intrinsics.areEqual(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor)) {
            String str = composeViewDetails.backgroundColor;
            if (str == null) {
                str = "transparent";
            }
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
        }
        if (!Intrinsics.areEqual(this.imageData, composeImageThingy.imageData) && (imageDataUrl = composeImageThingy.getImageDataUrl()) != null) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_IMAGE, "url(" + imageDataUrl + ')');
        }
        if (this.viewDetails.isHidden() != composeViewDetails.isHidden()) {
            map.put("visibility", composeViewDetails.isHidden() ? "hidden" : "visible");
        }
        if (map.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.metadata = map;
        return CollectionsKt.listOf(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(Constants.WHITE_SPACE_STRING);
        generateImageCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        Intrinsics.checkNotNullExpressionValue(cssSelector, "viewDetails.cssSelector");
        return cssSelector;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @NotNull
    protected final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public List<SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @Nullable
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(@Nullable SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeImageThingy)) {
            ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
            if (Intrinsics.areEqual(this.viewDetails, composeImageThingy.viewDetails) && Intrinsics.areEqual(this.imageData, composeImageThingy.imageData) && Intrinsics.areEqual(this.backgroundColor, composeImageThingy.backgroundColor)) {
                return false;
            }
        }
        return true;
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(@NotNull List<? extends SessionReplayViewThingyInterface> subviews) {
        Intrinsics.checkNotNullParameter(subviews, "subviews");
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }
}
