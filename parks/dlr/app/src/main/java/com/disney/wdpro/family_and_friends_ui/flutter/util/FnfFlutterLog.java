package com.disney.wdpro.family_and_friends_ui.flutter.util;

import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import gn.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfFlutterLog;", "", "<init>", "()V", "TAG", "", "d", "", AlertDialogFragment.MESSAGE, OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "e", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfFlutterLog {

    @NotNull
    public static final FnfFlutterLog INSTANCE = new FnfFlutterLog();

    @NotNull
    private static final String TAG = "FnFFlutter";

    private FnfFlutterLog() {
    }

    public final int d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        return e.a("FnFFlutter: " + message, new Object[0]);
    }

    public final int e(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        return e.d("FnFFlutter: " + message, new Object[0]);
    }

    public final int w(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, AlertDialogFragment.MESSAGE);
        return e.l("FnFFlutter: " + message, new Object[0]);
    }
}
