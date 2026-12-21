package com.newrelic.agent.android.sessionReplay;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Base64;
import android.util.LruCache;
import android.widget.ImageView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayImageViewThingy implements SessionReplayViewThingyInterface {
    private static final String LOG_TAG = "SessionReplayImageViewThingy";
    private static final LruCache<String, String> imageCache = new LruCache<String, String>(Defaults.RESPONSE_BODY_LIMIT) { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayImageViewThingy.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        public int sizeOf(String str, String str2) {
            return str2.length() / Defaults.RESPONSE_BODY_LIMIT;
        }
    };
    private final String backgroundColor;
    private String imageData;
    private final ImageView.ScaleType scaleType;
    protected SessionReplayConfiguration sessionReplayConfiguration;
    protected SessionReplayLocalConfiguration sessionReplayLocalConfiguration;
    private final ViewDetails viewDetails;
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    public boolean shouldRecordSubviews = false;

    public SessionReplayImageViewThingy(ViewDetails viewDetails, ImageView imageView, AgentConfiguration agentConfiguration) {
        this.viewDetails = viewDetails;
        this.sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        this.sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        this.scaleType = imageView.getScaleType();
        this.backgroundColor = getBackgroundColor(imageView);
        if (shouldMaskImage(imageView)) {
            return;
        }
        this.imageData = getImageFromImageView(imageView);
    }

    private String getImageFromImageView(ImageView imageView) {
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null) {
                return null;
            }
            String strGenerateCacheKey = generateCacheKey(drawable, imageView);
            LruCache<String, String> lruCache = imageCache;
            String str = lruCache.get(strGenerateCacheKey);
            if (str != null) {
                return str;
            }
            Bitmap bitmapDrawableToBitmap = drawableToBitmap(drawable, imageView);
            if (bitmapDrawableToBitmap != null && !bitmapDrawableToBitmap.isRecycled()) {
                String strBitmapToBase64 = bitmapToBase64(bitmapDrawableToBitmap);
                if (strBitmapToBase64 != null) {
                    lruCache.put(strGenerateCacheKey, strBitmapToBase64);
                }
                return strBitmapToBase64;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private Bitmap drawableToBitmap(Drawable drawable, ImageView imageView) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof LayerDrawable) {
            Drawable firstBitmapDrawable = getFirstBitmapDrawable((LayerDrawable) drawable);
            if (firstBitmapDrawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) firstBitmapDrawable).getBitmap();
            }
        }
        if (drawable instanceof InsetDrawable) {
            Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
            if (drawable2 instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable2).getBitmap();
            }
        }
        return createBitmapFromDrawable(drawable, imageView);
    }

    private Bitmap createBitmapFromDrawable(Drawable drawable, ImageView imageView) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = imageView.getWidth();
            intrinsicHeight = imageView.getHeight();
        }
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageView.getContext().getResources().getDisplayMetrics(), intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.MULTIPLY);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private String generateCacheKey(Drawable drawable, ImageView imageView) {
        StringBuilder sb = new StringBuilder();
        sb.append(drawable.getClass().getSimpleName());
        sb.append("_");
        sb.append(drawable.hashCode());
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = imageView.getWidth();
            intrinsicHeight = imageView.getHeight();
        }
        sb.append("_");
        sb.append(intrinsicWidth);
        sb.append("x");
        sb.append(intrinsicHeight);
        sb.append("_");
        sb.append(this.scaleType.name());
        return sb.toString();
    }

    private static Drawable getFirstBitmapDrawable(LayerDrawable layerDrawable) {
        for (int i = 0; i < layerDrawable.getNumberOfLayers(); i++) {
            Drawable drawable = layerDrawable.getDrawable(i);
            if (drawable instanceof BitmapDrawable) {
                return drawable;
            }
        }
        return null;
    }

    private String bitmapToBase64(Bitmap bitmap) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.WEBP_LOSSY, 10, byteArrayOutputStream);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    byteArrayOutputStream.close();
                    return strEncodeToString;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception unused) {
                byteArrayOutputStream.close();
                return null;
            }
        } catch (Exception unused2) {
            return "";
        }
    }

    public String getImageDataUrl() {
        if (this.imageData == null) {
            return null;
        }
        return "data:image/webp;base64," + this.imageData;
    }

    public String getImageData() {
        return this.imageData;
    }

    public static void clearImageCache() {
        imageCache.evictAll();
    }

    public static String getCacheStats() {
        LruCache<String, String> lruCache = imageCache;
        return String.format("Cache stats - Size: %d, Hits: %d, Misses: %d", Integer.valueOf(lruCache.size()), Integer.valueOf(lruCache.hitCount()), Integer.valueOf(lruCache.missCount()));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateImageCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateImageCss(sb);
        return sb.toString();
    }

    private void generateImageCss(StringBuilder sb) {
        sb.append("background-color: ");
        sb.append(this.backgroundColor);
        sb.append("; ");
        if (this.imageData != null) {
            sb.append("background-image: url(");
            sb.append(getImageDataUrl());
            sb.append("); ");
        }
        sb.append("background-size: ");
        sb.append(getBackgroundSizeFromScaleType());
        sb.append("; ");
        sb.append("background-repeat: no-repeat; ");
        sb.append("background-position: center; ");
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.getViewId(), Collections.EMPTY_LIST);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayImageViewThingy)) {
            return null;
        }
        HashMap map = new HashMap();
        if (!this.viewDetails.frame.equals(sessionReplayViewThingyInterface.getViewDetails().frame)) {
            map.put("left", sessionReplayViewThingyInterface.getViewDetails().frame.left + "px");
            map.put("top", sessionReplayViewThingyInterface.getViewDetails().frame.top + "px");
            map.put(OTUXParamsKeys.OT_UX_WIDTH, sessionReplayViewThingyInterface.getViewDetails().frame.width() + "px");
            map.put(OTUXParamsKeys.OT_UX_HEIGHT, sessionReplayViewThingyInterface.getViewDetails().frame.height() + "px");
        }
        String str = this.viewDetails.backgroundColor;
        if (str != null && !str.equals(sessionReplayViewThingyInterface.getViewDetails().backgroundColor)) {
            map.put("background-color", sessionReplayViewThingyInterface.getViewDetails().backgroundColor);
        }
        if (getImageData() != null) {
            SessionReplayImageViewThingy sessionReplayImageViewThingy = (SessionReplayImageViewThingy) sessionReplayViewThingyInterface;
            if (!getImageData().equals(sessionReplayImageViewThingy.getImageData())) {
                map.put("background-image", " url(" + sessionReplayImageViewThingy.getImageDataUrl() + ")");
            }
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.getViewId(), attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        rRWebElementNodeGenerateRRWebNode.attributes.metadata.put("style", generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    private String getBackgroundColor(ImageView imageView) {
        Drawable background = imageView.getBackground();
        if (background instanceof ColorDrawable) {
            return String.format("#%06X", Integer.valueOf(((ColorDrawable) background).getColor() & 16777215));
        }
        return "#CCCCCC";
    }

    /* JADX INFO: renamed from: com.newrelic.agent.android.sessionReplay.SessionReplayImageViewThingy$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private String getBackgroundSizeFromScaleType() {
        int i = AnonymousClass2.$SwitchMap$android$widget$ImageView$ScaleType[this.scaleType.ordinal()];
        if (i == 1) {
            return "100% 100%";
        }
        if (i == 2) {
            return "cover";
        }
        if (i == 3 || i == 4) {
            return "contain";
        }
        return "auto";
    }

    protected boolean shouldMaskImage(ImageView imageView) {
        return (this.sessionReplayConfiguration.isMaskAllImages() && !(Objects.equals(this.sessionReplayConfiguration.getMode(), "custom") && (hasUnmaskingTag(imageView) || isUnmaskedByClass(imageView)))) || (!this.sessionReplayConfiguration.isMaskAllImages() && (hasMaskingTag(imageView) || isMaskedByClass(imageView)));
    }

    private boolean hasMaskingTag(ImageView imageView) {
        Object tag = imageView.getTag();
        Object tag2 = imageView.getTag(R.id.newrelic_privacy);
        if ("nr-mask".equals(tag) || "nr-mask".equals(tag2)) {
            return true;
        }
        if (imageView.getTag() != null) {
            return this.sessionReplayConfiguration.shouldMaskViewTag(imageView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldMaskViewTag(imageView.getTag().toString());
        }
        return false;
    }

    private boolean hasUnmaskingTag(ImageView imageView) {
        Object tag = imageView.getTag();
        Object tag2 = imageView.getTag(R.id.newrelic_privacy);
        if ("nr-unmask".equals(tag) || "nr-unmask".equals(tag2)) {
            return true;
        }
        if (imageView.getTag() != null) {
            return this.sessionReplayConfiguration.shouldUnmaskViewTag(imageView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldUnmaskViewTag(imageView.getTag().toString());
        }
        return false;
    }

    private boolean isMaskedByClass(ImageView imageView) {
        return checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), imageView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getMaskedViewClasses(), imageView);
    }

    private boolean isUnmaskedByClass(ImageView imageView) {
        return checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), imageView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getUnmaskedViewClasses(), imageView);
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, ImageView imageView) {
        if (set == null) {
            return false;
        }
        for (Class<?> superclass = imageView.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }
}
