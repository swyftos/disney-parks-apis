package com.newrelic.agent.android.sessionReplay.compose;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.util.Log;
import android.util.LruCache;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.ImageCompressionUtils;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.internal.ComposePainterReflectionUtils;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ComposeImageThingy.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 P2\u00020\u0001:\u0001PB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010$2\u0006\u0010-\u001a\u00020'H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020\u0011H\u0002J\n\u00102\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u00103\u001a\u0004\u0018\u00010'2\u0006\u00104\u001a\u000205H\u0002J\u0016\u00106\u001a\b\u0012\u0004\u0012\u0002070!2\u0006\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\n2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010;\u001a\u00020\nH\u0016J\u0018\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010!2\u0006\u0010>\u001a\u00020\u0001H\u0016J\u0014\u0010?\u001a\u00020@2\n\u0010A\u001a\u00060Bj\u0002`CH\u0002J\b\u0010D\u001a\u00020\nH\u0016J\b\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020\nH\u0016J\b\u0010H\u001a\u000209H\u0016J\u000e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010!H\u0016J\n\u0010J\u001a\u0004\u0018\u000105H\u0016J\b\u0010K\u001a\u000209H\u0016J\u0012\u0010L\u001a\u00020\u001b2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0016J\u0016\u0010M\u001a\u00020@2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010N\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020\u0005H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0017X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "viewDetails", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "agentConfiguration", "Lcom/newrelic/agent/android/AgentConfiguration;", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/SemanticsNode;Lcom/newrelic/agent/android/AgentConfiguration;)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "backgroundSize", "getBackgroundSize", "()Ljava/lang/String;", "backgroundSize$delegate", "Lkotlin/Lazy;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "imageData", "imageDataUrl", "getImageDataUrl", "imageDataUrl$delegate", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "shouldRecordSubviews", "", "getShouldRecordSubviews", "()Z", "setShouldRecordSubviews", "(Z)V", "subviews", "", "bitmapToBase64", "bitmap", "Landroid/graphics/Bitmap;", "convertPainterToBase64", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "createBitmapFromPainter", "createBitmapFromVectorPainter", "vectorPainter", "Landroidx/compose/ui/graphics/vector/VectorPainter;", "extractBitmapFromAsyncImagePainter", "asyncImagePainter", "extractBitmapFromBitmapPainter", "bitmapPainter", "Landroidx/compose/ui/graphics/painter/BitmapPainter;", "extractContentScale", "extractImageFromModifierInfo", "extractPainterFromModifier", "modifier", "", "generateAdditionNodes", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "parentId", "", "generateCacheKey", "generateCssDescription", "generateDifferences", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "other", "generateImageCss", "", "cssBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "generateInlineCss", "generateRRWebNode", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "getCssSelector", "getParentViewId", "getSubviews", "getViewDetails", "getViewId", "hasChanged", "setSubviews", "shouldUnMaskImage", "node", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public class ComposeImageThingy implements SessionReplayViewThingyInterface {
    private static final String LOG_TAG = "ComposeImageThingy";
    private static final int MAX_CACHE_SIZE_BYTES = 52428800;
    private final String backgroundColor;

    /* JADX INFO: renamed from: backgroundSize$delegate, reason: from kotlin metadata */
    private final Lazy backgroundSize;
    private final ContentScale contentScale;
    private volatile String imageData;

    /* JADX INFO: renamed from: imageDataUrl$delegate, reason: from kotlin metadata */
    private final Lazy imageDataUrl;
    private final SemanticsNode semanticsNode;
    private final SessionReplayConfiguration sessionReplayConfiguration;
    private boolean shouldRecordSubviews;
    private List<? extends SessionReplayViewThingyInterface> subviews;
    private final ComposeViewDetails viewDetails;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ExecutorService imageExtractionExecutor = Executors.newCachedThreadPool();
    private static final ComposeImageThingy$Companion$imageCache$1 imageCache = new LruCache<String, String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$Companion$imageCache$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return value.length() * 2;
        }
    };

    public ComposeImageThingy(ComposeViewDetails composeViewDetails, SemanticsNode semanticsNode, AgentConfiguration agentConfiguration) {
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        this.semanticsNode = semanticsNode;
        this.subviews = CollectionsKt.emptyList();
        String str = composeViewDetails.backgroundColor;
        Intrinsics.checkNotNullExpressionValue(str, "viewDetails.backgroundColor");
        this.backgroundColor = str;
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        Intrinsics.checkNotNullExpressionValue(sessionReplayConfiguration, "agentConfiguration.sessionReplayConfiguration");
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        this.contentScale = extractContentScale();
        if (shouldUnMaskImage(semanticsNode)) {
            imageExtractionExecutor.execute(new Runnable() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ComposeImageThingy.m633_init_$lambda0(this.f$0);
                }
            });
        }
        this.imageDataUrl = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeImageThingy$imageDataUrl$2
            {
                super(0);
            }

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

            public final String invoke() {
                ContentScale contentScale = this.this$0.contentScale;
                if (Intrinsics.areEqual(contentScale, ContentScale.Companion.getFillBounds())) {
                    return ComposeSessionReplayConstants.CSS.FULL_SIZE;
                }
                if (Intrinsics.areEqual(contentScale, ContentScale.Companion.getCrop())) {
                    return ComposeSessionReplayConstants.CSS.COVER;
                }
                if (Intrinsics.areEqual(contentScale, ContentScale.Companion.getFit()) ? true : Intrinsics.areEqual(contentScale, ContentScale.Companion.getInside())) {
                    return ComposeSessionReplayConstants.CSS.CONTAIN;
                }
                if (Intrinsics.areEqual(contentScale, ContentScale.Companion.getFillWidth())) {
                    return ComposeSessionReplayConstants.CSS.FULL_WIDTH_AUTO_HEIGHT;
                }
                return Intrinsics.areEqual(contentScale, ContentScale.Companion.getFillHeight()) ? ComposeSessionReplayConstants.CSS.AUTO_WIDTH_FULL_HEIGHT : "auto";
            }
        });
    }

    /* JADX INFO: compiled from: ComposeImageThingy.kt */
    @Metadata(d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion;", "", "()V", "LOG_TAG", "", "MAX_CACHE_SIZE_BYTES", "", "imageCache", "com/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion$imageCache$1", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeImageThingy$Companion$imageCache$1;", "imageExtractionExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "clearImageCache", "", "getCacheStats", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void clearImageCache() {
            ComposeImageThingy.imageCache.evictAll();
            Log.d("ComposeImageThingy", "Image cache cleared");
        }

        public final String getCacheStats() {
            return "Cache stats - Size: " + ComposeImageThingy.imageCache.size() + ", Hits: " + ComposeImageThingy.imageCache.hitCount() + ", Misses: " + ComposeImageThingy.imageCache.missCount();
        }
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    protected final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m633_init_$lambda0(ComposeImageThingy composeImageThingy) {
        Intrinsics.checkNotNullParameter(composeImageThingy, "this$0");
        try {
            composeImageThingy.imageData = composeImageThingy.extractImageFromModifierInfo();
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error extracting image", e);
        }
    }

    private final ContentScale extractContentScale() {
        return ContentScale.Companion.getFit();
    }

    private final String extractImageFromModifierInfo() {
        try {
            Iterator it = this.semanticsNode.getLayoutInfo().getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = ((ModifierInfo) it.next()).getModifier();
                String simpleName = modifier.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "modifierClassName");
                if (!StringsKt.contains$default(simpleName, ComposeSessionReplayConstants.PainterClassNames.PAINTER, false, 2, (Object) null)) {
                    String name = modifier.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "modifier.javaClass.name");
                    if (!StringsKt.contains$default(name, ComposeSessionReplayConstants.PainterClassNames.FOUNDATION_IMAGE, false, 2, (Object) null)) {
                        String name2 = modifier.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "modifier.javaClass.name");
                        if (!StringsKt.contains$default(name2, ComposeSessionReplayConstants.PainterClassNames.PAINTER_MODIFIER, false, 2, (Object) null)) {
                            continue;
                        }
                    }
                }
                Painter painterExtractPainterFromModifier = extractPainterFromModifier(modifier);
                if (painterExtractPainterFromModifier != null) {
                    return convertPainterToBase64(painterExtractPainterFromModifier);
                }
            }
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error extracting image from modifier info", e);
        }
        return null;
    }

    private final Painter extractPainterFromModifier(Object modifier) {
        return ComposePainterReflectionUtils.INSTANCE.extractPainterFromModifier(modifier);
    }

    private final String convertPainterToBase64(Painter painter) {
        Bitmap bitmapExtractBitmapFromAsyncImagePainter;
        try {
            String strGenerateCacheKey = generateCacheKey(painter);
            ComposeImageThingy$Companion$imageCache$1 composeImageThingy$Companion$imageCache$1 = imageCache;
            String str = composeImageThingy$Companion$imageCache$1.get(strGenerateCacheKey);
            if (str != null) {
                Log.d("ComposeImageThingy", "Cache hit for image: " + strGenerateCacheKey);
                return str;
            }
            if (painter instanceof BitmapPainter) {
                bitmapExtractBitmapFromAsyncImagePainter = extractBitmapFromBitmapPainter((BitmapPainter) painter);
            } else if (painter instanceof VectorPainter) {
                bitmapExtractBitmapFromAsyncImagePainter = createBitmapFromVectorPainter((VectorPainter) painter);
            } else {
                String simpleName = painter.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "painter.javaClass.simpleName");
                bitmapExtractBitmapFromAsyncImagePainter = StringsKt.contains$default(simpleName, ComposeSessionReplayConstants.PainterClassNames.ASYNC_IMAGE_PAINTER, false, 2, (Object) null) ? extractBitmapFromAsyncImagePainter(painter) : createBitmapFromPainter(painter);
            }
            if (bitmapExtractBitmapFromAsyncImagePainter != null && !bitmapExtractBitmapFromAsyncImagePainter.isRecycled()) {
                String strBitmapToBase64 = bitmapToBase64(bitmapExtractBitmapFromAsyncImagePainter);
                if (strBitmapToBase64 != null) {
                    composeImageThingy$Companion$imageCache$1.put(strGenerateCacheKey, strBitmapToBase64);
                    Log.d("ComposeImageThingy", "Cached image data for key: " + strGenerateCacheKey);
                }
                return strBitmapToBase64;
            }
            return null;
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error converting painter to Base64", e);
        }
    }

    private final Bitmap extractBitmapFromBitmapPainter(BitmapPainter bitmapPainter) {
        return ComposePainterReflectionUtils.INSTANCE.extractBitmapFromBitmapPainter(bitmapPainter);
    }

    private final Bitmap createBitmapFromVectorPainter(VectorPainter vectorPainter) {
        int iIntValue;
        try {
            long j = vectorPainter.getIntrinsicSize-NH-jbRc();
            float f = Size.getWidth-impl(j);
            int iIntValue2 = 24;
            if (Float.isInfinite(f) || Float.isNaN(f)) {
                Integer numValueOf = Integer.valueOf(this.viewDetails.frame.width());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : 24;
            } else {
                iIntValue = (int) Size.getWidth-impl(j);
            }
            float f2 = Size.getHeight-impl(j);
            if (Float.isInfinite(f2) || Float.isNaN(f2)) {
                Integer numValueOf2 = Integer.valueOf(this.viewDetails.frame.height());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
            } else {
                iIntValue2 = (int) Size.getHeight-impl(j);
            }
            if (iIntValue > 0 && iIntValue2 > 0) {
                Bitmap bitmapExtractCachedBitmapFromVectorPainter = ComposePainterReflectionUtils.INSTANCE.extractCachedBitmapFromVectorPainter(vectorPainter);
                if (bitmapExtractCachedBitmapFromVectorPainter != null) {
                    Log.d("ComposeImageThingy", "Successfully extracted cached bitmap from VectorPainter");
                    return bitmapExtractCachedBitmapFromVectorPainter;
                }
                Log.w("ComposeImageThingy", "Could not extract vector data from VectorPainter using reflection");
                return null;
            }
            Log.w("ComposeImageThingy", "Invalid dimensions for VectorPainter: " + iIntValue + 'x' + iIntValue2);
            return null;
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error creating bitmap from VectorPainter", e);
            return null;
        }
    }

    private final Bitmap extractBitmapFromAsyncImagePainter(Painter asyncImagePainter) {
        try {
            Log.d("ComposeImageThingy", "Attempting to extract bitmap from AsyncImagePainter");
            Bitmap bitmapExtractBitmapFromAsyncImagePath = ComposePainterReflectionUtils.INSTANCE.extractBitmapFromAsyncImagePath(asyncImagePainter);
            if (bitmapExtractBitmapFromAsyncImagePath != null) {
                Log.d("ComposeImageThingy", "Successfully extracted bitmap from AsyncImagePainter path");
                return bitmapExtractBitmapFromAsyncImagePath;
            }
            Painter delegatePainter = ComposePainterReflectionUtils.INSTANCE.getDelegatePainter(asyncImagePainter);
            if (delegatePainter == null) {
                Log.w("ComposeImageThingy", "Could not extract bitmap from AsyncImagePainter, creating placeholder");
                return null;
            }
            Log.d("ComposeImageThingy", "Found delegate painter: " + delegatePainter.getClass().getSimpleName());
            if (delegatePainter instanceof BitmapPainter) {
                return extractBitmapFromBitmapPainter((BitmapPainter) delegatePainter);
            }
            if (delegatePainter instanceof VectorPainter) {
                return createBitmapFromVectorPainter((VectorPainter) delegatePainter);
            }
            return null;
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error extracting bitmap from AsyncImagePainter", e);
            return null;
        }
    }

    private final Bitmap createBitmapFromPainter(Painter painter) {
        int iWidth;
        int iHeight;
        try {
            long j = painter.getIntrinsicSize-NH-jbRc();
            float f = Size.getWidth-impl(j);
            if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                iWidth = (int) Size.getWidth-impl(j);
            } else {
                iWidth = this.viewDetails.frame.width();
            }
            float f2 = Size.getHeight-impl(j);
            if (!Float.isInfinite(f2) && !Float.isNaN(f2)) {
                iHeight = (int) Size.getHeight-impl(j);
            } else {
                iHeight = this.viewDetails.frame.height();
            }
            if (iWidth > 0 && iHeight > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.ARGB_8888);
                Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
                new Canvas(bitmapCreateBitmap).drawColor(0, PorterDuff.Mode.MULTIPLY);
                Log.d("ComposeImageThingy", "Cannot directly draw Compose Painter to Android Canvas");
                return bitmapCreateBitmap;
            }
            return null;
        } catch (Exception e) {
            Log.e("ComposeImageThingy", "Error creating bitmap from painter", e);
            return null;
        }
    }

    private final String generateCacheKey(Painter painter) {
        long j = painter.getIntrinsicSize-NH-jbRc();
        StringBuilder sb = new StringBuilder();
        sb.append(painter.getClass().getSimpleName());
        sb.append('_');
        sb.append(painter.hashCode());
        if (j != Size.Companion.getUnspecified-NH-jbRc()) {
            float f = Size.getWidth-impl(j);
            if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                float f2 = Size.getHeight-impl(j);
                if (!Float.isInfinite(f2) && !Float.isNaN(f2)) {
                    sb.append('_');
                    sb.append((int) Size.getWidth-impl(j));
                    sb.append('x');
                    sb.append((int) Size.getHeight-impl(j));
                }
            }
        }
        sb.append('_');
        sb.append(this.contentScale.getClass().getSimpleName());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private final String bitmapToBase64(Bitmap bitmap) {
        return ImageCompressionUtils.bitmapToBase64(bitmap);
    }

    private final String getImageDataUrl() {
        return (String) this.imageDataUrl.getValue();
    }

    private final boolean shouldUnMaskImage(SemanticsNode node) {
        String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
        if (ComposeSessionReplayConstants.Modes.CUSTOM.equals(this.sessionReplayConfiguration.getMode())) {
            return (ComposeSessionReplayConstants.PrivacyTags.MASK.equals(effectivePrivacyTag) || this.sessionReplayConfiguration.isMaskAllImages()) ? false : true;
        }
        return true;
    }

    private final String getBackgroundSize() {
        return (String) this.backgroundSize.getValue();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> subviews) {
        Intrinsics.checkNotNullParameter(subviews, "subviews");
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        Intrinsics.checkNotNullExpressionValue(cssSelector, "viewDetails.cssSelector");
        return cssSelector;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateImageCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateImageCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    private final void generateImageCss(StringBuilder cssBuilder) {
        if (this.imageData != null) {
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
            return;
        }
        cssBuilder.append("background-color: #CCCCCC; ");
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface other) {
        String imageDataUrl;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof ComposeImageThingy)) {
            return CollectionsKt.emptyList();
        }
        HashMap map = new HashMap(8);
        ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
        ComposeViewDetails composeViewDetails = composeImageThingy.viewDetails;
        if (!Intrinsics.areEqual(this.viewDetails.frame, composeViewDetails.frame)) {
            HashMap map2 = map;
            map2.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Intrinsics.areEqual(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor)) {
            String str = composeViewDetails.backgroundColor;
            Intrinsics.checkNotNullExpressionValue(str, "otherViewDetails.backgroundColor");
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
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        Map<String, String> map = rRWebElementNodeGenerateRRWebNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map, "node.attributes.metadata");
        map.put("style", generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(parentId, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeImageThingy)) {
            ComposeImageThingy composeImageThingy = (ComposeImageThingy) other;
            if (Intrinsics.areEqual(this.viewDetails, composeImageThingy.viewDetails) && Intrinsics.areEqual(this.imageData, composeImageThingy.imageData) && Intrinsics.areEqual(this.backgroundColor, composeImageThingy.backgroundColor)) {
                return false;
            }
        }
        return true;
    }
}
