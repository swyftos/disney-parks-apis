package com.newrelic.agent.android.sessionReplay.internal;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.widget.TextView;
import androidx.compose.ui.Modifier;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d3.v;
import java.lang.reflect.Field;
import w2.j0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class ReflectionUtils {
    private static final String TAG = "ReflectionUtils";
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static Class<?> rnBackgroundDrawableClass = null;
    private static Field rnBackgroundColorField = null;
    private static Class<?> rnCompositeBackgroundDrawableClass = null;
    private static Field rnCompositeBackgroundField = null;
    private static Class<?> rnCSSBackgroundDrawableClass = null;
    private static Field rnCSSBackgroundColorField = null;
    private static Class<?> rnReactViewBackgroundDrawableClass = null;
    private static Field rnReactViewBackgroundColorField = null;
    private static boolean rnReflectionInitialized = false;
    private static boolean rnReflectionFailed = false;

    public static Paint getFillPaint(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return null;
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mFillPaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            log.debug("ReflectionUtils: Failed to get fill paint from GradientDrawable: " + e.getMessage());
            return null;
        }
    }

    public static j0 getLayoutNode(v vVar) {
        try {
            Field declaredField = v.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            return (j0) declaredField.get(vVar);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            log.debug("ReflectionUtils: Failed to get LayoutNode from SemanticsNode: " + e.getMessage());
            return null;
        }
    }

    public static float getPaddingBottom(Modifier modifier) throws ClassNotFoundException {
        return getPaddingField(modifier, "bottom");
    }

    public static float getPaddingEnd(Modifier modifier) throws ClassNotFoundException {
        return getPaddingField(modifier, "end");
    }

    private static float getPaddingField(Modifier modifier, String str) throws ClassNotFoundException {
        try {
            Field declaredField = Class.forName("androidx.compose.foundation.layout.PaddingElement").getDeclaredField(str);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(modifier);
            if (obj != null) {
                return ((Float) obj).floatValue();
            }
            return 0.0f;
        } catch (ClassCastException e) {
            log.debug("ReflectionUtils: Failed to cast padding field '" + str + "' to float: " + e.getMessage());
            return 0.0f;
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            log.debug("ReflectionUtils: Failed to get padding field '" + str + "' from PaddingElement: " + e2.getMessage());
            return 0.0f;
        }
    }

    public static float getPaddingStart(Modifier modifier) throws ClassNotFoundException {
        return getPaddingField(modifier, "start");
    }

    public static float getPaddingTop(Modifier modifier) throws ClassNotFoundException {
        return getPaddingField(modifier, ComposeSessionReplayConstants.CSS.TOP);
    }

    public static androidx.compose.ui.layout.v getPlaceable(j0 j0Var) {
        try {
            Field declaredField = j0.class.getDeclaredField("J");
            declaredField.setAccessible(true);
            return (androidx.compose.ui.layout.v) declaredField.get(j0Var);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            log.debug("ReflectionUtils: Failed to get Placeable from LayoutNode: " + e.getMessage());
            return null;
        }
    }

    public static Integer getReactNativeBackgroundColor(Drawable drawable) {
        Object obj;
        if (drawable == null) {
            return null;
        }
        initializeReactNativeReflection();
        if (!rnReflectionInitialized) {
            return null;
        }
        try {
            Class<?> cls = rnCompositeBackgroundDrawableClass;
            if (cls != null && rnCompositeBackgroundField != null && cls.isInstance(drawable) && (obj = rnCompositeBackgroundField.get(drawable)) != null) {
                return getReactNativeBackgroundColor((Drawable) obj);
            }
            Class<?> cls2 = rnCSSBackgroundDrawableClass;
            if (cls2 != null && rnCSSBackgroundColorField != null && cls2.isInstance(drawable)) {
                return Integer.valueOf(rnCSSBackgroundColorField.getInt(drawable));
            }
            Class<?> cls3 = rnReactViewBackgroundDrawableClass;
            if (cls3 != null && rnReactViewBackgroundColorField != null && cls3.isInstance(drawable)) {
                return Integer.valueOf(rnReactViewBackgroundColorField.getInt(drawable));
            }
            Class<?> cls4 = rnBackgroundDrawableClass;
            if (cls4 != null && rnBackgroundColorField != null && cls4.isInstance(drawable)) {
                return Integer.valueOf(rnBackgroundColorField.getInt(drawable));
            }
            return null;
        } catch (IllegalAccessException e) {
            log.debug("ReflectionUtils: Failed to access React Native background color field: " + e.getMessage());
        } catch (Exception e2) {
            log.error("ReflectionUtils: Unexpected error extracting React Native background color: " + e2.getMessage());
        }
    }

    public static Spannable getReactNativeSpannable(TextView textView) {
        if (textView == null) {
            return null;
        }
        try {
            try {
                Object objInvoke = textView.getClass().getMethod("getSpanned", null).invoke(textView, null);
                if (objInvoke instanceof Spannable) {
                    return (Spannable) objInvoke;
                }
            } catch (NoSuchMethodException unused) {
                log.debug("ReflectionUtils: getSpanned() method not found, trying field access");
            }
            Field declaredField = textView.getClass().getDeclaredField("mSpanned");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(textView);
            if (obj instanceof Spannable) {
                return (Spannable) obj;
            }
        } catch (IllegalAccessException e) {
            log.debug("ReflectionUtils: Cannot access mSpanned field: " + e.getMessage());
        } catch (NoSuchFieldException e2) {
            log.debug("ReflectionUtils: mSpanned field not found in TextView (not a ReactTextView): " + e2.getMessage());
        } catch (Exception e3) {
            log.error("ReflectionUtils: Unexpected error getting React Native Spannable: " + e3.getMessage());
        }
        return null;
    }

    public static Paint getStrokePaint(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return null;
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mStrokePaint");
            declaredField.setAccessible(true);
            return (Paint) declaredField.get(gradientDrawable);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            log.debug("ReflectionUtils: Failed to get stroke paint from GradientDrawable: " + e.getMessage());
            return null;
        }
    }

    private static void initializeReactNativeReflection() {
        boolean z;
        if (rnReflectionInitialized || rnReflectionFailed) {
            return;
        }
        try {
            try {
                try {
                    Class<?> cls = Class.forName("com.facebook.react.uimanager.drawable.CSSBackgroundDrawable");
                    rnCSSBackgroundDrawableClass = cls;
                    Field declaredField = cls.getDeclaredField("mColor");
                    rnCSSBackgroundColorField = declaredField;
                    declaredField.setAccessible(true);
                    z = true;
                } catch (ClassNotFoundException unused) {
                    log.debug("ReflectionUtils: CSSBackgroundDrawable not found (not a newer React Native app)");
                    z = false;
                }
            } catch (NoSuchFieldException e) {
                log.warn("ReflectionUtils: CSSBackgroundDrawable found but mColor field missing: " + e.getMessage());
                z = false;
            }
            try {
                Class<?> cls2 = Class.forName("com.facebook.react.views.view.ReactViewBackgroundDrawable");
                rnReactViewBackgroundDrawableClass = cls2;
                Field declaredField2 = cls2.getDeclaredField("mColor");
                rnReactViewBackgroundColorField = declaredField2;
                declaredField2.setAccessible(true);
                z = true;
            } catch (ClassNotFoundException unused2) {
                log.debug("ReflectionUtils: ReactViewBackgroundDrawable not found (not an older React Native app)");
            } catch (NoSuchFieldException e2) {
                log.warn("ReflectionUtils: ReactViewBackgroundDrawable found but mColor field missing: " + e2.getMessage());
            }
            try {
                try {
                    Class<?> cls3 = Class.forName("com.facebook.react.uimanager.drawable.BackgroundDrawable");
                    rnBackgroundDrawableClass = cls3;
                    Field declaredField3 = cls3.getDeclaredField(OTUXParamsKeys.OT_UX_BACKGROUND_COLOR);
                    rnBackgroundColorField = declaredField3;
                    declaredField3.setAccessible(true);
                    z = true;
                } catch (ClassNotFoundException unused3) {
                    log.debug("ReflectionUtils: BackgroundDrawable not found (not a middle-version React Native app)");
                }
            } catch (NoSuchFieldException e3) {
                log.warn("ReflectionUtils: BackgroundDrawable found but backgroundColor field missing: " + e3.getMessage());
            }
            try {
                try {
                    Class<?> cls4 = Class.forName("com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
                    rnCompositeBackgroundDrawableClass = cls4;
                    Field declaredField4 = cls4.getDeclaredField(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
                    rnCompositeBackgroundField = declaredField4;
                    declaredField4.setAccessible(true);
                } catch (NoSuchFieldException e4) {
                    log.warn("ReflectionUtils: CompositeBackgroundDrawable found but background field missing: " + e4.getMessage());
                }
            } catch (ClassNotFoundException unused4) {
                log.debug("ReflectionUtils: CompositeBackgroundDrawable not found (not used in this React Native version)");
            }
            if (z) {
                rnReflectionInitialized = true;
                log.debug("ReflectionUtils: React Native reflection initialized successfully");
            } else {
                rnReflectionFailed = true;
                log.debug("ReflectionUtils: No React Native drawable classes found - not a React Native app");
            }
        } catch (Exception e5) {
            log.error("ReflectionUtils: Unexpected error during React Native reflection initialization: " + e5.getMessage());
            rnReflectionFailed = true;
        }
    }

    public static boolean isReactNativeBackgroundDrawable(Drawable drawable) {
        if (drawable == null) {
            return false;
        }
        initializeReactNativeReflection();
        if (!rnReflectionInitialized) {
            return false;
        }
        Class<?> cls = rnCompositeBackgroundDrawableClass;
        if (cls != null && cls.isInstance(drawable)) {
            return true;
        }
        Class<?> cls2 = rnCSSBackgroundDrawableClass;
        if (cls2 != null && cls2.isInstance(drawable)) {
            return true;
        }
        Class<?> cls3 = rnReactViewBackgroundDrawableClass;
        if (cls3 != null && cls3.isInstance(drawable)) {
            return true;
        }
        Class<?> cls4 = rnBackgroundDrawableClass;
        return cls4 != null && cls4.isInstance(drawable);
    }
}
