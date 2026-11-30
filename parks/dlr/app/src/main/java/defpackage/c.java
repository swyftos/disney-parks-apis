package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.bumptech.glide.request.i;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.transportation.car_finder_ui.R;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qh.b;
import rh.d;
import zg.j;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\r\u0010\b\u001a1\u0010\u0012\u001a\u00020\u0003*\u00020\u00002\b\b\u0003\u0010\u000e\u001a\u00020\u00012\b\b\u0003\u0010\u000f\u001a\u00020\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0015\u001a\u00020\u0003*\u00020\u00142\b\b\u0003\u0010\u000e\u001a\u00020\u00012\b\b\u0003\u0010\u000f\u001a\u00020\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0019\u001a\u00020\u0003*\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0003*\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010\u001f\u001a\u00020\u0003*\u00020\u001e¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010$\u001a\u00020#*\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b$\u0010%\u001a'\u0010)\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\u00020\u0003*\u00020\u001b2\b\b\u0002\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-\u001a#\u00100\u001a\u00020\u0003*\u00020\u001b2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010+\u001a\u00020\u0006¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Landroidx/fragment/app/Fragment;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "resultCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "f", "(Landroidx/fragment/app/Fragment;I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "c", "(Landroidx/fragment/app/Fragment;)Z", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "permission", "d", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Z", "a", "title", "message", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "j", "(Landroidx/fragment/app/Fragment;IILcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Landroidx/fragment/app/r;", "k", "(Landroidx/fragment/app/r;IILcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Landroid/widget/ImageView;", "imageUrl", "e", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Landroid/widget/TextView;", "g", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "h", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "n", "(Lkotlin/sequences/Sequence;)[I", "textView", "icon", "otherView", "o", "(Landroid/widget/TextView;Landroid/view/View;Landroid/view/View;)V", "isDoublePicker", "i", "(Landroid/widget/TextView;Z)V", "Landroid/content/Context;", "context", "b", "(Landroid/widget/TextView;Landroid/content/Context;Z)V", "car-locator-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUiUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiUtils.kt\nUiUtilsKt\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,258:1\n32#2,2:259\n*S KotlinDebug\n*F\n+ 1 UiUtils.kt\nUiUtilsKt\n*L\n171#1:259,2\n*E\n"})
public final class c {

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0010\u0010\t\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"c$a", "Lph/c;", "Landroid/graphics/drawable/Drawable;", "placeholder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onLoadCleared", "(Landroid/graphics/drawable/Drawable;)V", "resource", "Lqh/b;", "transition", "onResourceReady", "(Landroid/graphics/drawable/Drawable;Lqh/b;)V", "car-locator-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ph.c<Drawable> {
        final /* synthetic */ TextView a;

        a(TextView textView) {
            this.a = textView;
        }

        public void onLoadCleared(Drawable placeholder) {
        }

        public /* bridge */ /* synthetic */ void onResourceReady(Object obj, b bVar) {
            onResourceReady((Drawable) obj, (b<? super Drawable>) bVar);
        }

        public void onResourceReady(Drawable resource, b<? super Drawable> transition) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.a.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, resource, (Drawable) null);
        }
    }

    public static final boolean a(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Context context = fragment.getContext();
        float f = Settings.Global.getFloat(context != null ? context.getContentResolver() : null, "animator_duration_scale", 1.0f);
        Context context2 = fragment.getContext();
        float f2 = Settings.Global.getFloat(context2 != null ? context2.getContentResolver() : null, "transition_animation_scale", 1.0f);
        Context context3 = fragment.getContext();
        return (f == 0.0f || f2 == 0.0f || Settings.Global.getFloat(context3 != null ? context3.getContentResolver() : null, "window_animation_scale", 1.0f) == 0.0f) ? false : true;
    }

    public static final void b(@NotNull TextView textView, @NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        textView.setTextColor(androidx.core.content.a.getColor(context, z ? R.color.hyperion_cool_gray_700 : R.color.hyperion_slate_900));
    }

    public static final boolean c(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        return d(fragment, "android.permission.ACCESS_FINE_LOCATION") && d(fragment, "android.permission.ACCESS_COARSE_LOCATION");
    }

    public static final boolean d(@NotNull Fragment fragment, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "permission");
        return androidx.core.content.a.checkSelfPermission(fragment.requireContext(), str) == 0;
    }

    public static final void e(@NotNull ImageView imageView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str != null) {
            com.bumptech.glide.b.u(imageView).l(str).t0(new i().g0(new d(str))).g(j.e).D0(imageView);
        }
    }

    public static final void f(@NotNull Fragment fragment, int i) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intent intent = new Intent(fragment.requireContext(), (Class<?>) FtueActivity.class);
        intent.setAction("ftue_start_lob");
        intent.putExtra("feature", "CarLocator");
        fragment.startActivityForResult(intent, i);
    }

    public static final void g(@NotNull TextView textView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            com.bumptech.glide.b.u(textView).l(str).t0(new i().g0(new d(str))).g(j.e).A0(new a(textView));
        }
    }

    public static final void h(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = TransformationUtilsKt.toPx(89);
        constraintLayout.setLayoutParams(layoutParams);
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(constraintLayout);
        cVar.y(0, 3, 0, 4, n(x0.a(constraintLayout)), (float[]) null, 2);
        cVar.i(constraintLayout);
    }

    public static final void i(@NotNull TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextAppearance(z ? R.style.TWDCFont_Light_B3 : R.style.TWDCFont_Heavy_B1_MidnightB);
    }

    public static final void j(@NotNull Fragment fragment, int i, int i2, @Nullable ErrorBannerFragment.d dVar) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        boolean z = dVar != null;
        com.disney.wdpro.support.dialog.c.b bVarW = new com.disney.wdpro.support.dialog.c.b(fragment.getString(i2), fragment.getClass().getSimpleName(), fragment.requireActivity()).g().C(fragment.getString(i)).w(com.disney.wdpro.support.dialog.c.a.ERROR);
        if (z) {
            bVarW.B();
            bVarW.c(dVar);
        }
        bVarW.y();
    }

    public static final void k(@NotNull r rVar, int i, int i2, @Nullable ErrorBannerFragment.d dVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        boolean z = dVar != null;
        com.disney.wdpro.support.dialog.c.b bVarW = new com.disney.wdpro.support.dialog.c.b(rVar.getString(i2), rVar.getClass().getSimpleName(), rVar).g().C(rVar.getString(i)).w(com.disney.wdpro.support.dialog.c.a.ERROR);
        if (z) {
            bVarW.B();
            bVarW.c(dVar);
        }
        bVarW.y();
    }

    public static /* synthetic */ void l(Fragment fragment, int i, int i2, ErrorBannerFragment.d dVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = R.string.error_title;
        }
        if ((i3 & 2) != 0) {
            i2 = R.string.error_message;
        }
        if ((i3 & 4) != 0) {
            dVar = null;
        }
        j(fragment, i, i2, dVar);
    }

    public static /* synthetic */ void m(r rVar, int i, int i2, ErrorBannerFragment.d dVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = R.string.error_title;
        }
        if ((i3 & 2) != 0) {
            i2 = R.string.error_message;
        }
        if ((i3 & 4) != 0) {
            dVar = null;
        }
        k(rVar, i, i2, dVar);
    }

    @NotNull
    public static final int[] n(@NotNull Sequence<? extends View> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((View) it.next()).getId()));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    public static final void o(@NotNull TextView textView, @NotNull View view, @Nullable View view2) {
        String strSubstring;
        String strSubstring2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(view, "icon");
        List<String> listLines = StringsKt.lines(textView.getText().toString());
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (String str : listLines) {
            int i3 = i2 + 1;
            if (str.length() > 0 || i2 != listLines.size()) {
                String str2 = str + "\n";
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                arrayList.add(str2);
            }
            i2 = i3;
        }
        int width = (textView.getWidth() - view.getWidth()) - TransformationUtilsKt.toPx(12);
        int iMax = Math.max(((view.getHeight() + TransformationUtilsKt.toPx(4)) - (view2 != null ? view2.getHeight() : 0)) / textView.getLineHeight(), 2);
        int iBreakText = textView.getPaint().breakText(textView.getText(), 0, textView.getText().length(), true, width, null);
        int i4 = 0;
        while (i4 < iMax) {
            String str3 = (String) arrayList.get(i4);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default(StringsKt.take((String) arrayList.get(i4), iBreakText), " ", 0, false, 6, (Object) null);
            if (iLastIndexOf$default != -1) {
                strSubstring = str3.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strSubstring2 = str3.substring(iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            } else {
                strSubstring = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                strSubstring2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            arrayList.set(i4, strSubstring + "\n");
            i4++;
            arrayList.set(i4, strSubstring2 + arrayList.get(i4));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList.subList(iMax + 1, arrayList.size()), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        StringBuilder sb = new StringBuilder();
        if (iMax >= 0) {
            while (true) {
                sb.append((String) arrayList.get(i));
                if (i == iMax) {
                    break;
                } else {
                    i++;
                }
            }
        }
        sb.append(strJoinToString$default);
        textView.setText(sb.toString());
    }
}
