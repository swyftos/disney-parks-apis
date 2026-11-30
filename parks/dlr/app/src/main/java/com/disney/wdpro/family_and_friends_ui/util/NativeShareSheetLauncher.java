package com.disney.wdpro.family_and_friends_ui.util;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.mime.MimeTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/NativeShareSheetLauncher;", "", "<init>", "()V", "presentShareSheet", "", "activity", "Landroid/app/Activity;", ImagesContract.URL, "", "title", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeShareSheetLauncher {

    @NotNull
    public static final NativeShareSheetLauncher INSTANCE = new NativeShareSheetLauncher();

    private NativeShareSheetLauncher() {
    }

    public static /* synthetic */ void presentShareSheet$default(NativeShareSheetLauncher nativeShareSheetLauncher, Activity activity, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        nativeShareSheetLauncher.presentShareSheet(activity, str, str2);
    }

    public final void presentShareSheet(@NotNull Activity activity, @NotNull String url, @Nullable String title) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(MimeTypes.PLAIN_TEXT);
        if (title != null && !StringsKt.isBlank(title)) {
            intent.putExtra("android.intent.extra.SUBJECT", title);
        }
        if (title != null && !StringsKt.isBlank(title)) {
            url = title + "\n" + url;
        }
        intent.putExtra("android.intent.extra.TEXT", url);
        if (title == null) {
            title = "Share";
        }
        activity.startActivity(Intent.createChooser(intent, title));
    }
}
