package com.newrelic.agent.android.sessionReplay.internal;

import android.util.Log;
import androidx.media3.container.NalUnitUtil;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectionBaseGetter.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0004J\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ReflectionBaseGetter;", "", "targetClassName", "", "(Ljava/lang/String;)V", "targetClass", "Ljava/lang/Class;", "getTargetClass", "()Ljava/lang/Class;", "getField", "Ljava/lang/reflect/Field;", "fieldName", "getTargetClassName", "isAvailable", "", "isInstance", "obj", "loadClass", HexAttribute.HEX_ATTR_CLASS_NAME, "getFieldValue", "instance", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public class ReflectionBaseGetter {
    private static final String LOG_TAG = "ReflectionBaseGetter";
    private final Class<?> targetClass;
    private final String targetClassName;
    public static final int $stable = 8;

    public ReflectionBaseGetter(String str) {
        Intrinsics.checkNotNullParameter(str, "targetClassName");
        this.targetClassName = str;
        this.targetClass = loadClass(str);
    }

    protected final Class<?> getTargetClass() {
        return this.targetClass;
    }

    private final Class<?> loadClass(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException unused) {
            Log.d(LOG_TAG, "Class not found: " + className + " (may not be available in this Compose version)");
            return null;
        } catch (Exception e) {
            Log.w(LOG_TAG, "Error loading class: " + className, e);
            return null;
        }
    }

    protected final Field getField(String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class<?> cls = this.targetClass;
        if (cls == null) {
            return null;
        }
        try {
            Field declaredField = cls.getDeclaredField(fieldName);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException unused) {
            Log.d(LOG_TAG, "Field '" + fieldName + "' not found in " + cls.getSimpleName() + " (may have been renamed/removed)");
            return null;
        } catch (SecurityException e) {
            Log.w(LOG_TAG, "Security exception accessing field '" + fieldName + "' in " + cls.getSimpleName(), e);
            return null;
        } catch (Exception e2) {
            Log.w(LOG_TAG, "Error getting field '" + fieldName + "' from " + cls.getSimpleName(), e2);
            return null;
        }
    }

    public final boolean isInstance(Object obj) {
        Class<?> cls;
        if (obj == null || (cls = this.targetClass) == null) {
            return false;
        }
        return cls.isInstance(obj);
    }

    public final String getTargetClassName() {
        Class<?> cls = this.targetClass;
        String simpleName = cls != null ? cls.getSimpleName() : null;
        return simpleName == null ? "Unknown" : simpleName;
    }

    protected final Object getFieldValue(Field field, Object obj) {
        Intrinsics.checkNotNullParameter(field, "<this>");
        if (obj == null) {
            return null;
        }
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            Log.w(LOG_TAG, "Cannot access field '" + field.getName() + '\'', e);
            return null;
        } catch (IllegalArgumentException e2) {
            Log.w(LOG_TAG, "Invalid argument for field '" + field.getName() + '\'', e2);
            return null;
        } catch (Exception e3) {
            Log.w(LOG_TAG, "Error getting field value '" + field.getName() + '\'', e3);
            return null;
        }
    }

    public final boolean isAvailable() {
        return this.targetClass != null;
    }
}
