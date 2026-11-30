package com.disney.flutter.oneid_flutter.common;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.OneIDState;
import com.disney.id.android.OneIDStateCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIdStateDelegate.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/flutter/oneid_flutter/common/OneIdStateDelegate;", "Lcom/disney/id/android/OneIDStateCallback;", "onReady", "Lkotlin/Function0;", "", "onFailure", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "stateChange", "state", "Lcom/disney/id/android/OneIDState;", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIdStateDelegate implements OneIDStateCallback {
    private final Function0<Unit> onFailure;
    private final Function0<Unit> onReady;

    public OneIdStateDelegate(Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(function0, "onReady");
        Intrinsics.checkNotNullParameter(function1, "onFailure");
        this.onReady = function0;
        this.onFailure = function1;
    }

    @Override // com.disney.id.android.OneIDStateCallback
    public void stateChange(OneIDState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == OneIDState.Ready) {
            this.onReady.invoke();
        } else if (state == OneIDState.PermanentFailure) {
            this.onFailure.invoke();
        }
    }
}
