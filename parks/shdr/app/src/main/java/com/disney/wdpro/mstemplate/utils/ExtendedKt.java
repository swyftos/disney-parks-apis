package com.disney.wdpro.mstemplate.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.support.permission.Permission;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000X\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\t*\u00020\b*\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0012\u001a\u00020\u0010\"\b\b\u0000\u0010\t*\u00020\b*\u00028\u00002\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\n*\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u00020\u0010*\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\n*\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010!\u001a\u00020\n\"\u0004\b\u0000\u0010\t*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010$\u001a\u00020\u0000*\u00020#¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010$\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b$\u0010\u0002\u001a\u0011\u0010&\u001a\u00020\u0000*\u00020\u0014¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010(\u001a\u00020\u0000*\u00020\u0014¢\u0006\u0004\b(\u0010'\"2\u0010.\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\b*\u00028\u00002\u0006\u0010)\u001a\u00020\r8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\"2\u00101\u001a\u00020\r\"\b\b\u0000\u0010\t*\u00020\b*\u00028\u00002\u0006\u0010)\u001a\u00020\r8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-¨\u00062"}, d2 = {"", "align4", "(I)I", "align2", "", UIProperty.align, "closestAlign", "(Ljava/lang/Number;I)I", "Landroid/view/View;", "T", "", "clickEnable", "(Landroid/view/View;)Z", "", "delay", "Lkotlin/Function1;", "", "block", "clickWithTrigger", "(Landroid/view/View;JLkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "hasMediaPermission", "(Landroid/content/Context;)Z", "Landroid/app/Activity;", "requestMediaPermission", "(Landroid/app/Activity;)V", "", "formatTime", "(J)Ljava/lang/String;", "isGif", "(Ljava/lang/String;)Z", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "isIndexAvailable", "(Ljava/util/Collection;I)Z", "", "dpToPx", "(F)I", "screenWidth", "(Landroid/content/Context;)I", "screenHeight", UIProperty.action_value, "getTriggerLastTime", "(Landroid/view/View;)J", "setTriggerLastTime", "(Landroid/view/View;J)V", "triggerLastTime", "getTriggerDelay", "setTriggerDelay", "triggerDelay", "msTemplate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExtendedKt {
    public static final int align2(int i) {
        return closestAlign(Integer.valueOf(i), 2);
    }

    public static final int align4(int i) {
        return closestAlign(Integer.valueOf(i), 4);
    }

    private static final boolean clickEnable(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - getTriggerLastTime(view) >= getTriggerDelay(view);
        setTriggerLastTime(view, jCurrentTimeMillis);
        return z;
    }

    public static final void clickWithTrigger(final View view, long j, final Function1 block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        setTriggerDelay(view, j);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mstemplate.utils.ExtendedKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExtendedKt.clickWithTrigger$lambda$0(view, block, view2);
            }
        });
    }

    public static /* synthetic */ void clickWithTrigger$default(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 800;
        }
        clickWithTrigger(view, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickWithTrigger$lambda$0(View view, Function1 function1, View view2) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (clickEnable(view)) {
            function1.invoke(view);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view2);
        NBSActionInstrumentation.onClickEventExit();
    }

    private static final int closestAlign(Number number, int i) {
        double d = i;
        return ((int) ((number.doubleValue() + (d / ((double) 2))) / d)) * i;
    }

    public static final int dpToPx(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final int dpToPx(int i) {
        return (int) ((i * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final String formatTime(long j) {
        long j2 = j / ((long) 1000);
        long j3 = 60;
        long j4 = j2 / j3;
        long j5 = j2 % j3;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final long getTriggerDelay(View view) {
        if (view.getTag(R.id.triggerDelayKey) == null) {
            return -1L;
        }
        Object tag = view.getTag(R.id.triggerDelayKey);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) tag).longValue();
    }

    private static final long getTriggerLastTime(View view) {
        if (view.getTag(R.id.triggerLastTimeKey) == null) {
            return 0L;
        }
        Object tag = view.getTag(R.id.triggerLastTimeKey);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) tag).longValue();
    }

    public static final boolean hasMediaPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            return ContextCompat.checkSelfPermission(context, Permission.READ_MEDIA_IMAGES) == 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") == 0;
        }
        return ContextCompat.checkSelfPermission(context, Permission.READ_EXTERNAL_STORAGE) == 0;
    }

    public static final boolean isGif(String str) {
        String upperCase;
        Intrinsics.checkNotNullParameter(str, "<this>");
        String fileSuffix = FileExt.INSTANCE.getFileSuffix(str);
        if (fileSuffix != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            upperCase = fileSuffix.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return Intrinsics.areEqual(upperCase, "GIF");
    }

    public static final boolean isIndexAvailable(Collection collection, int i) {
        return collection != null && i >= 0 && i < collection.size();
    }

    public static final void requestMediaPermission(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT >= 33) {
            ActivityCompat.requestPermissions(activity, new String[]{Permission.READ_MEDIA_IMAGES, "android.permission.READ_MEDIA_VIDEO"}, 1001);
        } else {
            ActivityCompat.requestPermissions(activity, new String[]{Permission.READ_EXTERNAL_STORAGE}, 1001);
        }
    }

    public static final int screenHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        WindowManager windowManager = (WindowManager) VideoTemplateContext.INSTANCE.getInstance().getContext().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }

    public static final int screenWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        WindowManager windowManager = (WindowManager) VideoTemplateContext.INSTANCE.getInstance().getContext().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.x;
    }

    private static final void setTriggerDelay(View view, long j) {
        view.setTag(R.id.triggerDelayKey, Long.valueOf(j));
    }

    private static final void setTriggerLastTime(View view, long j) {
        view.setTag(R.id.triggerLastTimeKey, Long.valueOf(j));
    }
}
