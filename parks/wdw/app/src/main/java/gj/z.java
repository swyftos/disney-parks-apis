package gj;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lgj/z;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/view/ViewGroup;", "viewGroup", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Landroid/view/ViewGroup;)Z", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)Z", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewUtils.kt\ncom/contentsquare/android/core/utils/ViewUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1#2:54\n1549#3:55\n1620#3,3:56\n1726#3,3:59\n*S KotlinDebug\n*F\n+ 1 ViewUtils.kt\ncom/contentsquare/android/core/utils/ViewUtils\n*L\n42#1:55\n42#1:56,3\n43#1:59,3\n*E\n"})
public final class z {

    @NotNull
    public static final z a = new z();

    private z() {
    }

    private final boolean a(ViewGroup viewGroup) {
        IntRange intRangeUntil = RangesKt.until(0, viewGroup.getChildCount());
        ArrayList<View> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        IntIterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(it.nextInt()));
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        for (View view : arrayList) {
            if (view.getWidth() != 0 && view.getHeight() != 0) {
                return false;
            }
        }
        return true;
    }

    @SuppressLint({"UseKtx"})
    public final boolean b(View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean boolValueOf = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        boolean z = viewGroup != null && viewGroup.getChildCount() == 0;
        boolean z2 = view.getVisibility() == 0;
        boolean z3 = view.getWidth() > 0 && view.getHeight() > 0;
        try {
            Result.Companion companion = Result.Companion;
            Drawable background = view.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                boolValueOf = Boolean.valueOf((colorDrawable.getColor() >>> 24) == 0);
            }
            obj = Result.constructor-impl(boolValueOf);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        Boolean bool2 = (Boolean) obj;
        boolean z4 = viewGroup != null && viewGroup.getChildCount() > 0 && a(viewGroup);
        if (viewGroup != null && z2 && z3 && Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            return z || z4;
        }
        return false;
    }

    public final boolean c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getWidth() == 0 && view.getHeight() == 0 && !(view instanceof ViewGroup);
    }
}
