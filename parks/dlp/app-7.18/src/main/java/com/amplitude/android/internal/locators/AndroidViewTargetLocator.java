package com.amplitude.android.internal.locators;

import android.view.View;
import android.widget.Button;
import com.amplitude.android.internal.ViewResourceUtils;
import com.amplitude.android.internal.ViewTarget;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\n\u001a\u00020\u000b*\u00020\u0007H\u0002J\f\u0010\f\u001a\u00020\r*\u00020\u0007H\u0002J*\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0015\u001a\u00020\r*\u00020\u00072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/amplitude/android/internal/locators/AndroidViewTargetLocator;", "Lcom/amplitude/android/internal/locators/ViewTargetLocator;", "()V", "coordinates", "", "hierarchy", "", "Landroid/view/View;", "getHierarchy", "(Landroid/view/View;)Ljava/lang/String;", "createViewTarget", "Lcom/amplitude/android/internal/ViewTarget;", "isViewTappable", "", "locate", "", "targetPosition", "Lkotlin/Pair;", "", "targetType", "Lcom/amplitude/android/internal/ViewTarget$Type;", "touchWithinBounds", "position", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewTargetLocator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewTargetLocator.kt\ncom/amplitude/android/internal/locators/AndroidViewTargetLocator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
public final class AndroidViewTargetLocator implements ViewTargetLocator {
    private final int[] coordinates = new int[2];

    @Override // com.amplitude.android.internal.locators.ViewTargetLocator
    @Nullable
    public ViewTarget locate(@NotNull Object obj, @NotNull Pair<Float, Float> pair, @NotNull ViewTarget.Type type) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(pair, "targetPosition");
        Intrinsics.checkNotNullParameter(type, "targetType");
        View view = obj instanceof View ? (View) obj : null;
        if (view == null) {
            return null;
        }
        View view2 = (View) obj;
        if (!touchWithinBounds(view2, pair) || type != ViewTarget.Type.Clickable || !isViewTappable(view2)) {
            view = null;
        }
        if (view != null) {
            return createViewTarget(view2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    private final ViewTarget createViewTarget(View view) {
        String string;
        CharSequence text;
        String canonicalName = view.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = view.getClass().getSimpleName();
        }
        String str = canonicalName;
        String resourceIdWithFallback = ViewResourceUtils.INSTANCE.getResourceIdWithFallback(view);
        String hierarchy = getHierarchy(view);
        Object tag = view.getTag();
        if (tag == null) {
            string = null;
        } else {
            if (!(tag instanceof String) && !(tag instanceof Number) && !(tag instanceof Boolean) && !(tag instanceof Character)) {
                tag = null;
            }
            if (tag != null) {
                string = tag.toString();
            } else {
                string = null;
            }
        }
        Button button = view instanceof Button ? (Button) view : null;
        return new ViewTarget(view, str, resourceIdWithFallback, string, (button == null || (text = button.getText()) == null) ? null : text.toString(), "android_view", hierarchy);
    }

    private final boolean touchWithinBounds(View view, Pair pair) {
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        view.getLocationOnScreen(this.coordinates);
        int[] iArr = this.coordinates;
        int i = iArr[0];
        int i2 = iArr[1];
        return fFloatValue >= ((float) i) && fFloatValue <= ((float) (i + view.getWidth())) && fFloatValue2 >= ((float) i2) && fFloatValue2 <= ((float) (i2 + view.getHeight()));
    }

    private final boolean isViewTappable(View view) {
        return view.isClickable() && view.getVisibility() == 0;
    }

    private final String getHierarchy(View view) {
        ArrayList arrayList = new ArrayList();
        while (view != null) {
            String simpleName = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "currentView.javaClass.simpleName");
            arrayList.add(simpleName);
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return CollectionsKt.joinToString$default(arrayList, " → ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
