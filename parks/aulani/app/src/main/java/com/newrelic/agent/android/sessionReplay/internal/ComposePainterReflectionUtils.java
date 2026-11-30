package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.media3.container.NalUnitUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ComposePainterReflectionUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u0001J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposePainterReflectionUtils;", "", "()V", "LOG_TAG", "", "extractBitmapFromAsyncImagePath", "Landroid/graphics/Bitmap;", "asyncImagePainter", "Landroidx/compose/ui/graphics/painter/Painter;", "extractBitmapFromBitmapPainter", "bitmapPainter", "Landroidx/compose/ui/graphics/painter/BitmapPainter;", "extractCachedBitmapFromVectorPainter", "vectorPainter", "Landroidx/compose/ui/graphics/vector/VectorPainter;", "extractPainterFromModifier", "modifier", "extractRootGroupFromVectorPainter", "getDelegatePainter", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class ComposePainterReflectionUtils {
    public static final int $stable = 0;
    public static final ComposePainterReflectionUtils INSTANCE = new ComposePainterReflectionUtils();
    private static final String LOG_TAG = "ComposePainterReflectionUtils";

    private ComposePainterReflectionUtils() {
    }

    public final Painter extractPainterFromModifier(Object modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        try {
            String[] strArr = {"painter", "intrinsicPainter", "imagePainter"};
            for (int i = 0; i < 3; i++) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                    continue;
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
            }
            Method[] declaredMethods = modifier.getClass().getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "methods");
            for (Method method : declaredMethods) {
                String name = method.getName();
                Intrinsics.checkNotNullExpressionValue(name, "method.name");
                if (StringsKt.contains(name, "painter", true) && method.getParameterCount() == 0 && Painter.class.isAssignableFrom(method.getReturnType())) {
                    try {
                        method.setAccessible(true);
                        Object objInvoke = method.invoke(modifier, new Object[0]);
                        if (objInvoke instanceof Painter) {
                            return (Painter) objInvoke;
                        }
                        continue;
                    } catch (Exception unused2) {
                        continue;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            Log.e(LOG_TAG, "Error extracting painter using reflection", e);
            return null;
        }
    }

    public final Bitmap extractBitmapFromBitmapPainter(BitmapPainter bitmapPainter) {
        Intrinsics.checkNotNullParameter(bitmapPainter, "bitmapPainter");
        try {
            Field declaredField = bitmapPainter.getClass().getDeclaredField("image");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(bitmapPainter);
            ImageBitmap imageBitmap = obj instanceof ImageBitmap ? (ImageBitmap) obj : null;
            if (imageBitmap != null) {
                return AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap);
            }
            return null;
        } catch (Exception e) {
            Log.e(LOG_TAG, "Error extracting bitmap from BitmapPainter", e);
            return null;
        }
    }

    public final Bitmap extractCachedBitmapFromVectorPainter(VectorPainter vectorPainter) {
        Intrinsics.checkNotNullParameter(vectorPainter, "vectorPainter");
        try {
            Field declaredField = vectorPainter.getClass().getDeclaredField("vector");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(vectorPainter);
            if (obj == null) {
                Log.w(LOG_TAG, "Vector field is null in VectorPainter");
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("cacheDrawScope");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                Log.w(LOG_TAG, "cacheDrawScope field is null in vector");
                return null;
            }
            Field declaredField3 = obj2.getClass().getDeclaredField("mCachedImage");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 == null) {
                Log.w(LOG_TAG, "mCachedImage field is null in cacheDrawScope");
                return null;
            }
            Field declaredField4 = obj3.getClass().getDeclaredField("bitmap");
            declaredField4.setAccessible(true);
            Object obj4 = declaredField4.get(obj3);
            if (obj4 instanceof Bitmap) {
                Log.d(LOG_TAG, "Successfully extracted cached bitmap from VectorPainter");
                return (Bitmap) obj4;
            }
            if (obj4 instanceof ImageBitmap) {
                Log.d(LOG_TAG, "Successfully extracted cached ImageBitmap from VectorPainter");
                return AndroidImageBitmap_androidKt.asAndroidBitmap((ImageBitmap) obj4);
            }
            return null;
        } catch (IllegalAccessException e) {
            Log.w(LOG_TAG, "Cannot access field in VectorPainter structure: " + e.getMessage());
        } catch (NoSuchFieldException e2) {
            Log.w(LOG_TAG, "Field not found in VectorPainter structure: " + e2.getMessage());
        } catch (Exception e3) {
            Log.e(LOG_TAG, "Error extracting cached bitmap from VectorPainter", e3);
        }
    }

    public final Object extractRootGroupFromVectorPainter(VectorPainter vectorPainter) {
        Intrinsics.checkNotNullParameter(vectorPainter, "vectorPainter");
        try {
            Field declaredField = vectorPainter.getClass().getDeclaredField("rootGroup");
            declaredField.setAccessible(true);
            return declaredField.get(vectorPainter);
        } catch (Exception unused) {
            String[] strArr = {"group", "vectorGroup", "root"};
            for (int i = 0; i < 3; i++) {
                try {
                    Field declaredField2 = vectorPainter.getClass().getDeclaredField(strArr[i]);
                    declaredField2.setAccessible(true);
                    Object obj = declaredField2.get(vectorPainter);
                    if (obj != null) {
                        return obj;
                    }
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    public final Bitmap extractBitmapFromAsyncImagePath(Painter asyncImagePainter) {
        Intrinsics.checkNotNullParameter(asyncImagePainter, "asyncImagePainter");
        try {
            Field declaredField = asyncImagePainter.getClass().getDeclaredField("_painter");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(asyncImagePainter);
            if (obj == null) {
                Log.w(LOG_TAG, "_painter field is null in painter");
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("image");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                Log.w(LOG_TAG, "image field is null in _painter");
                return null;
            }
            Field declaredField3 = obj2.getClass().getDeclaredField("bitmap");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 instanceof Bitmap) {
                Log.d(LOG_TAG, "Successfully extracted bitmap from AsyncImagePainter path");
                return (Bitmap) obj3;
            }
            if (obj3 instanceof ImageBitmap) {
                Log.d(LOG_TAG, "Successfully extracted ImageBitmap from AsyncImagePainter path");
                return AndroidImageBitmap_androidKt.asAndroidBitmap((ImageBitmap) obj3);
            }
            return null;
        } catch (IllegalAccessException e) {
            Log.w(LOG_TAG, "Cannot access field in AsyncImagePainter path: " + e.getMessage());
        } catch (NoSuchFieldException e2) {
            Log.w(LOG_TAG, "Field not found in AsyncImagePainter path: " + e2.getMessage());
        } catch (Exception e3) {
            Log.e(LOG_TAG, "Error extracting bitmap from AsyncImagePainter path", e3);
        }
    }

    public final Painter getDelegatePainter(Painter asyncImagePainter) {
        Intrinsics.checkNotNullParameter(asyncImagePainter, "asyncImagePainter");
        try {
            String[] strArr = {"delegate", "painter", "currentPainter", "wrappedPainter"};
            for (int i = 0; i < 4; i++) {
                try {
                    Field declaredField = asyncImagePainter.getClass().getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(asyncImagePainter);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                    continue;
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
            }
            return null;
        } catch (Exception e) {
            Log.e(LOG_TAG, "Error getting delegate painter from AsyncImagePainter", e);
            return null;
        }
    }
}
