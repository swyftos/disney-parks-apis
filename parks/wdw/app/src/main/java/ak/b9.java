package ak;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nJsonViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonViewHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/viewtojson/JsonViewHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,153:1\n260#2:154\n*S KotlinDebug\n*F\n+ 1 JsonViewHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/viewtojson/JsonViewHelper\n*L\n69#1:154\n*E\n"})
public final class b9 {
    @JvmStatic
    @NotNull
    public static final q8 a(@NotNull View view, @NotNull sg sgVar, @NotNull a0 a0Var, @Nullable ui.a aVar) {
        q8.a aVar2;
        boolean zAreEqual;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sgVar, "viewBitmapProviderResult");
        Intrinsics.checkNotNullParameter(a0Var, "screenGraphParameters");
        le leVar = new le(new ze());
        String simpleName = view.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "view.javaClass.simpleName");
        String strA = leVar.a(view);
        Intrinsics.checkNotNullParameter(simpleName, "className");
        Intrinsics.checkNotNullParameter(strA, "fullPath");
        cj.c cVar = new cj.c("JsonMetadataView");
        if (aVar == null || !aVar.b(view)) {
            aVar2 = (aVar == null || !aVar.g(view)) ? q8.a.VIEW : q8.a.ANDROID_VIEWS_HANDLER;
        } else {
            aVar2 = q8.a.ANDROID_COMPOSE_VIEW;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        e8 e8Var = new e8(view.getWidth(), view.getHeight(), iArr[0], iArr[1], view.getZ(), null, null, false, 0.0f, 992);
        e8Var.h = view.getVisibility() == 0;
        if (a0Var.a) {
            zAreEqual = Intrinsics.areEqual(view, a0Var.c);
        } else {
            zAreEqual = !(view instanceof ViewGroup) || (view.getBackground() instanceof LayerDrawable) || (view instanceof WebView) || gj.g.h(view, "CollapsingToolbarLayout");
        }
        if (zAreEqual) {
            e8Var.f = sgVar.b(view);
        } else if (a0Var.b) {
            Intrinsics.checkNotNullParameter(view, "view");
            Drawable background = view.getBackground();
            e8Var.g = background instanceof ColorDrawable ? gj.g.o(((ColorDrawable) background).getColor()) : "#00FFFFFF";
            Intrinsics.checkNotNullParameter(view, "view");
            e8Var.i = ((view instanceof ViewGroup) && (view.getBackground() instanceof ColorDrawable)) ? view.getAlpha() : 1.0f;
        }
        Boolean bool = (aVar2 == q8.a.ANDROID_VIEWS_HANDLER || gj.z.a.b(view)) ? Boolean.FALSE : null;
        e8Var.j = bool;
        String strA2 = wi.a(view, "null");
        Intrinsics.checkNotNullExpressionValue(strA2, "getResourceEntryName(vie…urceUtils.NULL_STRING_ID)");
        cj.c cVar2 = lc.f;
        Intrinsics.checkNotNullParameter(view, "view");
        si.a aVarA = lc.a.a(view);
        String str = aVarA != null && aVarA.getIsMain() ? "0" : null;
        q8 q8Var = new q8();
        JSONObject jSONObjectA = e8Var.a();
        Intrinsics.checkNotNullParameter(jSONObjectA, "<set-?>");
        q8Var.g = jSONObjectA;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("class_name", simpleName);
            jSONObject.put("fullpath", strA);
            jSONObject.put("child_order", 0);
        } catch (JSONException e) {
            wd.a(cVar, "Failed to build metadata object", e);
            jSONObject = new JSONObject();
        }
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        q8Var.c = jSONObject;
        Intrinsics.checkNotNullParameter(strA2, "<set-?>");
        q8Var.a = strA2;
        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
        q8Var.i = aVar2;
        q8Var.b = str;
        return q8Var;
    }
}
