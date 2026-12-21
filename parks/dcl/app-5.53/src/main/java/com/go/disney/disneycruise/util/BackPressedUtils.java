package com.go.disney.disneycruise.util;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.app.navigation.BackPressHandler;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BackPressedUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/util/BackPressedUtils;", "", "<init>", "()V", "getFragmentBackKeyPressHandled", "T", "Lcom/go/disney/disneycruise/app/navigation/BackPressHandler;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)Lcom/go/disney/disneycruise/app/navigation/BackPressHandler;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBackPressedUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackPressedUtils.kt\ncom/go/disney/disneycruise/util/BackPressedUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class BackPressedUtils {
    public static final BackPressedUtils INSTANCE = new BackPressedUtils();

    private BackPressedUtils() {
    }

    public final <T extends BackPressHandler> T getFragmentBackKeyPressHandled(FragmentActivity activity) {
        Object next;
        Intrinsics.checkNotNullParameter(activity, "activity");
        List fragments = activity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator it = fragments.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Fragment fragment = (Fragment) next;
            if ((fragment instanceof BackPressHandler) && fragment.isResumed()) {
                break;
            }
        }
        T t = (Fragment) next;
        if (t == null || !(t instanceof BackPressHandler)) {
            return null;
        }
        return t;
    }
}
