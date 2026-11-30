package co.ujet.android.smartaction.insession;

import android.content.Context;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.smartaction.InSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.ui.host.SmartActionActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/insession/SelectPhotoFromLibrarySmartAction;", "Lco/ujet/android/smartaction/InSessionSmartAction;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class SelectPhotoFromLibrarySmartAction extends InSessionSmartAction {
    public final CommunicationType a;

    public SelectPhotoFromLibrarySmartAction(CommunicationType communicationType) {
        Intrinsics.checkNotNullParameter(communicationType, "communicationType");
        this.a = communicationType;
    }

    @Override // co.ujet.android.smartaction.SmartAction
    public final SmartActionType a() {
        return SmartActionType.SELECT_PHOTO_FROM_LIBRARY;
    }

    @Override // co.ujet.android.smartaction.SmartAction
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = SmartActionActivity.i;
        SmartActionActivity.Companion.a(context, this.a, this);
    }
}
