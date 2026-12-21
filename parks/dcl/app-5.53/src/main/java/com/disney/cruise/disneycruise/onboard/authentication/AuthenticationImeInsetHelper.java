package com.disney.cruise.disneycruise.onboard.authentication;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.util.ImeInsetHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationImeInsetHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationImeInsetHelper;", "", "<init>", "()V", "applyImeInsets", "", "container", "Landroid/view/View;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AuthenticationImeInsetHelper {
    public static final AuthenticationImeInsetHelper INSTANCE = new AuthenticationImeInsetHelper();

    private AuthenticationImeInsetHelper() {
    }

    public final void applyImeInsets(View container, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ImeInsetHelper.applyImeInsets(container, recyclerView, ImeInsetHelper.BottomInsetStrategy.AUTHENTICATION);
    }
}
