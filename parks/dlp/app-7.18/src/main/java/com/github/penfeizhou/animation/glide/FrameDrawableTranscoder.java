package com.github.penfeizhou.animation.glide;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.github.penfeizhou.animation.apng.APNGDrawable;
import com.github.penfeizhou.animation.apng.decode.APNGDecoder;
import com.github.penfeizhou.animation.avif.AVIFDrawable;
import com.github.penfeizhou.animation.avif.decode.AVIFDecoder;
import com.github.penfeizhou.animation.decode.FrameSeqDecoder;
import com.github.penfeizhou.animation.gif.GifDrawable;
import com.github.penfeizhou.animation.gif.decode.GifDecoder;
import com.github.penfeizhou.animation.webp.WebPDrawable;
import com.github.penfeizhou.animation.webp.decode.WebPDecoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
class FrameDrawableTranscoder implements ResourceTranscoder {
    FrameDrawableTranscoder() {
    }

    public Resource transcode(Resource resource, Options options) {
        FrameSeqDecoder frameSeqDecoder = (FrameSeqDecoder) resource.get();
        boolean zBooleanValue = ((Boolean) options.get(AnimationDecoderOption.NO_ANIMATION_BOUNDS_MEASURE)).booleanValue();
        if (frameSeqDecoder instanceof APNGDecoder) {
            final APNGDrawable aPNGDrawable = new APNGDrawable((APNGDecoder) frameSeqDecoder);
            aPNGDrawable.setAutoPlay(false);
            aPNGDrawable.setNoMeasure(zBooleanValue);
            return new DrawableResource(aPNGDrawable) { // from class: com.github.penfeizhou.animation.glide.FrameDrawableTranscoder.1
                public Class getResourceClass() {
                    return Drawable.class;
                }

                public int getSize() {
                    return aPNGDrawable.getMemorySize();
                }

                public void recycle() {
                    aPNGDrawable.stop();
                }

                public void initialize() {
                    super.initialize();
                }
            };
        }
        if (frameSeqDecoder instanceof WebPDecoder) {
            final WebPDrawable webPDrawable = new WebPDrawable((WebPDecoder) frameSeqDecoder);
            webPDrawable.setAutoPlay(false);
            webPDrawable.setNoMeasure(zBooleanValue);
            return new DrawableResource(webPDrawable) { // from class: com.github.penfeizhou.animation.glide.FrameDrawableTranscoder.2
                public Class getResourceClass() {
                    return Drawable.class;
                }

                public int getSize() {
                    return webPDrawable.getMemorySize();
                }

                public void recycle() {
                    webPDrawable.stop();
                }

                public void initialize() {
                    super.initialize();
                }
            };
        }
        if (frameSeqDecoder instanceof GifDecoder) {
            final GifDrawable gifDrawable = new GifDrawable((GifDecoder) frameSeqDecoder);
            gifDrawable.setAutoPlay(false);
            gifDrawable.setNoMeasure(zBooleanValue);
            return new DrawableResource(gifDrawable) { // from class: com.github.penfeizhou.animation.glide.FrameDrawableTranscoder.3
                public Class getResourceClass() {
                    return Drawable.class;
                }

                public int getSize() {
                    return gifDrawable.getMemorySize();
                }

                public void recycle() {
                    gifDrawable.stop();
                }

                public void initialize() {
                    super.initialize();
                }
            };
        }
        if (!(frameSeqDecoder instanceof AVIFDecoder)) {
            return null;
        }
        final AVIFDrawable aVIFDrawable = new AVIFDrawable((AVIFDecoder) frameSeqDecoder);
        aVIFDrawable.setAutoPlay(false);
        aVIFDrawable.setNoMeasure(zBooleanValue);
        return new DrawableResource(aVIFDrawable) { // from class: com.github.penfeizhou.animation.glide.FrameDrawableTranscoder.4
            public Class getResourceClass() {
                return Drawable.class;
            }

            public int getSize() {
                return aVIFDrawable.getMemorySize();
            }

            public void recycle() {
                aVIFDrawable.stop();
            }

            public void initialize() {
                super.initialize();
            }
        };
    }
}
