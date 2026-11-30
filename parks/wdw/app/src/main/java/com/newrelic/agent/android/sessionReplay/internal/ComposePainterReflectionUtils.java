package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.z0;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l2.a;
import l2.d;
import m2.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposePainterReflectionUtils;", "", "<init>", "()V", "modifier", "Ll2/d;", "extractPainterFromModifier", "(Ljava/lang/Object;)Ll2/d;", "Ll2/a;", "bitmapPainter", "Landroid/graphics/Bitmap;", "extractBitmapFromBitmapPainter", "(Ll2/a;)Landroid/graphics/Bitmap;", "Lm2/q;", "vectorPainter", "extractCachedBitmapFromVectorPainter", "(Lm2/q;)Landroid/graphics/Bitmap;", "extractRootGroupFromVectorPainter", "(Lm2/q;)Ljava/lang/Object;", "asyncImagePainter", "extractBitmapFromAsyncImagePath", "(Ll2/d;)Landroid/graphics/Bitmap;", "getDelegatePainter", "(Ll2/d;)Ll2/d;", "", "LOG_TAG", "Ljava/lang/String;", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ComposePainterReflectionUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ComposePainterReflectionUtils INSTANCE = new ComposePainterReflectionUtils();

    @NotNull
    private static final String LOG_TAG = "ComposePainterReflectionUtils";

    private ComposePainterReflectionUtils() {
    }

    @Nullable
    public final Bitmap extractBitmapFromAsyncImagePath(@NotNull d asyncImagePainter) {
        Intrinsics.checkNotNullParameter(asyncImagePainter, "asyncImagePainter");
        try {
            Field declaredField = asyncImagePainter.getClass().getDeclaredField("_painter");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(asyncImagePainter);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("image");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return null;
            }
            Field declaredField3 = obj2.getClass().getDeclaredField("bitmap");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 instanceof Bitmap) {
                return (Bitmap) obj3;
            }
            if (obj3 instanceof z0) {
                return j.b((z0) obj3);
            }
            return null;
        } catch (IllegalAccessException e) {
            e.getMessage();
        } catch (NoSuchFieldException e2) {
            e2.getMessage();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final Bitmap extractBitmapFromBitmapPainter(@NotNull a bitmapPainter) {
        Intrinsics.checkNotNullParameter(bitmapPainter, "bitmapPainter");
        try {
            Field declaredField = bitmapPainter.getClass().getDeclaredField("image");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(bitmapPainter);
            z0 z0Var = obj instanceof z0 ? (z0) obj : null;
            if (z0Var != null) {
                return j.b(z0Var);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Bitmap extractCachedBitmapFromVectorPainter(@NotNull q vectorPainter) {
        Intrinsics.checkNotNullParameter(vectorPainter, "vectorPainter");
        try {
            Field declaredField = vectorPainter.getClass().getDeclaredField("vector");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(vectorPainter);
            if (obj == null) {
                return null;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("cacheDrawScope");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return null;
            }
            Field declaredField3 = obj2.getClass().getDeclaredField("mCachedImage");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 == null) {
                return null;
            }
            Field declaredField4 = obj3.getClass().getDeclaredField("bitmap");
            declaredField4.setAccessible(true);
            Object obj4 = declaredField4.get(obj3);
            if (obj4 instanceof Bitmap) {
                return (Bitmap) obj4;
            }
            if (obj4 instanceof z0) {
                return j.b((z0) obj4);
            }
            return null;
        } catch (IllegalAccessException e) {
            e.getMessage();
        } catch (NoSuchFieldException e2) {
            e2.getMessage();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final d extractPainterFromModifier(@NotNull Object modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        try {
            String[] strArr = {"painter", "intrinsicPainter", "imagePainter"};
            for (int i = 0; i < 3; i++) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof d) {
                        return (d) obj;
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
                if (StringsKt.contains((CharSequence) name, (CharSequence) "painter", true) && method.getParameterCount() == 0 && d.class.isAssignableFrom(method.getReturnType())) {
                    try {
                        method.setAccessible(true);
                        Object objInvoke = method.invoke(modifier, null);
                        if (objInvoke instanceof d) {
                            return (d) objInvoke;
                        }
                        continue;
                    } catch (Exception unused2) {
                        continue;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        return null;
    }

    @Nullable
    public final Object extractRootGroupFromVectorPainter(@NotNull q vectorPainter) {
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

    @Nullable
    public final d getDelegatePainter(@NotNull d asyncImagePainter) {
        Intrinsics.checkNotNullParameter(asyncImagePainter, "asyncImagePainter");
        try {
            String[] strArr = {"delegate", "painter", "currentPainter", "wrappedPainter"};
            for (int i = 0; i < 4; i++) {
                try {
                    Field declaredField = asyncImagePainter.getClass().getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(asyncImagePainter);
                    if (obj instanceof d) {
                        return (d) obj;
                    }
                    continue;
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                }
            }
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }
}
