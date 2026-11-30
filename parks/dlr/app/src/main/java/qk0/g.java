package qk0;

import android.view.MotionEvent;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqk0/g;", Utils.Str.EMPTY_STRING, "Landroid/view/MotionEvent;", "motionEvent", "Lkotlin/Function1;", "Lqk0/b;", "dispatch", "intercept", "(Landroid/view/MotionEvent;Lkotlin/jvm/functions/Function1;)Lqk0/b;", "curtains_release"}, k = 1, mv = {1, 4, 1})
public interface g {
    @NotNull
    b intercept(@NotNull MotionEvent motionEvent, @NotNull Function1<? super MotionEvent, ? extends b> dispatch);
}
